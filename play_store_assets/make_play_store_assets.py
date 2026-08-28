from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter, ImageFont


ROOT = Path(__file__).resolve().parent
RAW = ROOT / "raw"
OUT = ROOT / "final"
BACKGROUND = ROOT / "brand-background.png"

CANVAS = (1440, 2560)
GOLD = "#E4B54F"
CREAM = "#F8F3E8"
MUTED = "#C9C1D1"
INK = "#0B0913"

FONT_REGULAR = "/System/Library/Fonts/SFNS.ttf"
FONT_ROUNDED = "/System/Library/Fonts/SFNSRounded.ttf"
FONT_SERIF = "/System/Library/Fonts/NewYork.ttf"

SCREENS = [
    (
        "01-new-year-clean.png",
        "01-discover-your-tai-year.png",
        "DISCOVER YOUR TAI YEAR",
        "New Year, lunar month & cycle at a glance",
        (90, 2760),
    ),
    (
        "02-year-clean.png",
        "02-decode-the-60-year-cycle.png",
        "DECODE THE 60-YEAR CYCLE",
        "Stem, branch, element & animal across 5 traditions",
        (90, 2640),
    ),
    (
        "03-lakjeng-user.png",
        "03-calculate-with-lak-jeng.png",
        "CALCULATE WITH LAK JENG",
        "Shan year cycles & ahargaṇa, step by step",
        (100, 2780),
    ),
    (
        "04-lakni-user.png",
        "04-explore-lak-ni-calendar.png",
        "EXPLORE LAK-NI CALENDAR",
        "Tai Ahom year, day cycle & lunar phase",
        (100, 2780),
    ),
    (
        "05-cycle-clean.png",
        "05-see-all-60-terms.png",
        "SEE ALL 60 TERMS",
        "A complete visual reference from past to future",
        (90, 2760),
    ),
    (
        "06-sakkaraj-user.png",
        "06-connect-eras-and-new-years.png",
        "CONNECT ERAS & NEW YEARS",
        "Chula Sakarat, Buddhist Era, Thingyan & watat",
        (100, 2780),
    ),
]


def font(path: str, size: int) -> ImageFont.FreeTypeFont:
    return ImageFont.truetype(path, size=size)


def cover(image: Image.Image, size: tuple[int, int]) -> Image.Image:
    source = image.convert("RGB")
    ratio = max(size[0] / source.width, size[1] / source.height)
    resized = source.resize(
        (round(source.width * ratio), round(source.height * ratio)),
        Image.Resampling.LANCZOS,
    )
    left = (resized.width - size[0]) // 2
    top = (resized.height - size[1]) // 2
    return resized.crop((left, top, left + size[0], top + size[1]))


def base_canvas(size: tuple[int, int]) -> Image.Image:
    bg = cover(Image.open(BACKGROUND), size).convert("RGBA")
    shade = Image.new("RGBA", size, (5, 4, 11, 72))
    return Image.alpha_composite(bg, shade)


def fit_text(draw: ImageDraw.ImageDraw, text: str, max_width: int, start: int) -> ImageFont.FreeTypeFont:
    size = start
    while size > 36:
        candidate = font(FONT_ROUNDED, size)
        if draw.textbbox((0, 0), text, font=candidate)[2] <= max_width:
            return candidate
        size -= 2
    return font(FONT_ROUNDED, size)


def centered_text(draw: ImageDraw.ImageDraw, y: int, text: str, face: ImageFont.FreeTypeFont, fill: str) -> None:
    bounds = draw.textbbox((0, 0), text, font=face)
    x = (CANVAS[0] - (bounds[2] - bounds[0])) // 2
    draw.text((x + 3, y + 5), text, font=face, fill=(0, 0, 0, 155))
    draw.text((x, y), text, font=face, fill=fill)


def paste_rounded(canvas: Image.Image, image: Image.Image, box: tuple[int, int, int, int], radius: int) -> None:
    left, top, right, bottom = box
    target_size = (right - left, bottom - top)
    fitted = cover(image, target_size).convert("RGBA")

    shadow = Image.new("RGBA", canvas.size, (0, 0, 0, 0))
    shadow_draw = ImageDraw.Draw(shadow)
    shadow_draw.rounded_rectangle(
        (left - 18, top + 18, right + 18, bottom + 40),
        radius=radius + 10,
        fill=(0, 0, 0, 190),
    )
    canvas.alpha_composite(shadow.filter(ImageFilter.GaussianBlur(28)))

    mask = Image.new("L", target_size, 0)
    ImageDraw.Draw(mask).rounded_rectangle((0, 0, *target_size), radius=radius, fill=255)
    canvas.paste(fitted, (left, top), mask)
    ImageDraw.Draw(canvas).rounded_rectangle(box, radius=radius, outline=(228, 181, 79, 210), width=4)


def make_screenshot(source: str, output: str, headline: str, subtitle: str, crop_y: tuple[int, int]) -> None:
    canvas = base_canvas(CANVAS)
    draw = ImageDraw.Draw(canvas)

    pill = (520, 92, 920, 172)
    draw.rounded_rectangle(pill, radius=40, fill=(228, 181, 79, 34), outline=(228, 181, 79, 180), width=2)
    pill_font = font(FONT_ROUNDED, 35)
    centered_text(draw, 111, "TAI SEXAGENARY", pill_font, GOLD)

    title_font = fit_text(draw, headline, 1270, 84)
    centered_text(draw, 224, headline, title_font, CREAM)

    sub_font = fit_text(draw, subtitle, 1220, 45)
    centered_text(draw, 342, subtitle, sub_font, MUTED)

    raw = Image.open(RAW / source).convert("RGB")
    raw = raw.crop((0, crop_y[0], raw.width, min(crop_y[1], raw.height)))
    paste_rounded(canvas, raw, (140, 500, 1300, 2550), 56)

    OUT.mkdir(parents=True, exist_ok=True)
    canvas.convert("RGB").save(OUT / output, quality=95, optimize=True)


def draw_cycle_mark(draw: ImageDraw.ImageDraw, center: tuple[int, int], radius: int) -> None:
    x, y = center
    draw.ellipse((x - radius, y - radius, x + radius, y + radius), outline=GOLD, width=7)
    draw.ellipse((x - radius + 20, y - radius + 20, x + radius - 20, y + radius - 20), outline="#8A6D2E", width=4)
    tick = 16
    draw.rectangle((x - 3, y - radius - tick, x + 3, y - radius + 4), fill=GOLD)
    draw.rectangle((x - 3, y + radius - 4, x + 3, y + radius + tick), fill=GOLD)
    draw.rectangle((x - radius - tick, y - 3, x - radius + 4, y + 3), fill=GOLD)
    draw.rectangle((x + radius - 4, y - 3, x + radius + tick, y + 3), fill=GOLD)
    draw.ellipse((x - 11, y - 11, x + 11, y + 11), fill=GOLD)


def make_feature_graphic() -> None:
    size = (1024, 500)
    canvas = base_canvas(size)
    draw = ImageDraw.Draw(canvas)

    draw_cycle_mark(draw, (104, 110), 48)
    draw.text((178, 63), "TAI SEXAGENARY", font=font(FONT_SERIF, 59), fill=CREAM)
    draw.text((178, 133), "Your Tai calendar • the 60-year cycle", font=font(FONT_ROUNDED, 30), fill=GOLD)
    draw.text((70, 230), "YEAR • DAY • NEW YEAR", font=font(FONT_ROUNDED, 32), fill=CREAM)
    draw.text((70, 281), "5 traditions. One timeless cycle.", font=font(FONT_ROUNDED, 32), fill=MUTED)

    raw = Image.open(RAW / "02-year-clean.png").convert("RGB").crop((0, 300, 1440, 2290))
    paste_rounded(canvas, raw, (675, 62, 986, 610), 34)

    OUT.mkdir(parents=True, exist_ok=True)
    canvas.convert("RGB").save(OUT / "feature-graphic-1024x500.png", quality=95, optimize=True)


def main() -> None:
    for args in SCREENS:
        make_screenshot(*args)
    make_feature_graphic()
    for path in sorted(OUT.glob("*.png")):
        with Image.open(path) as image:
            print(f"{path.name}: {image.width}x{image.height}")


if __name__ == "__main__":
    main()
