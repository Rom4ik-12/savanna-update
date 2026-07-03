from PIL import Image

path = "/mnt/win_g/Projects/Minecraft/savanna-update/src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
img = Image.open(path).convert("RGBA")
pixels = img.load()

# Base wood color
wood_color = (139, 90, 43, 255)
# Dark border color
border_color = (100, 60, 30, 255)

# Top face: x=38 to 40, y=20 to 27
for x in range(38, 41):
    for y in range(20, 28):
        pixels[x, y] = wood_color

# Outline (simple 1px border around the top face)
for x in range(38, 41):
    pixels[x, 20] = border_color
    pixels[x, 27] = border_color
for y in range(20, 28):
    pixels[38, y] = border_color
    pixels[40, y] = border_color

img.save(path)
print("Fixed top face stripe")
