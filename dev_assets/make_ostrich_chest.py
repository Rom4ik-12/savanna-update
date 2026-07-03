from PIL import Image

path = "src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
img = Image.open(path).convert("RGBA")

# Draw a nice realistic mini-chest at (0, 34)
# Colors from vanilla chest
wood_base = (160, 110, 60, 255)
wood_dark = (110, 70, 30, 255)
wood_light = (180, 130, 80, 255)
iron = (200, 200, 200, 255)
iron_dark = (120, 120, 120, 255)

# Clear area (0, 34) to (28, 48)
for y in range(34, 48):
    for x in range(0, 28):
        img.putpixel((x, y), (0, 0, 0, 0))

def paint_rect(x1, y1, w, h, col, border=None):
    for y in range(y1, y1+h):
        for x in range(x1, x1+w):
            img.putpixel((x, y), col)
            if border:
                if x == x1 or x == x1+w-1 or y == y1 or y == y1+h-1:
                    img.putpixel((x, y), border)

# Top (x=8, y=34, w=4, h=8)
paint_rect(8, 34, 4, 8, wood_base, wood_dark)
# Bottom (x=12, y=34, w=4, h=8)
paint_rect(12, 34, 4, 8, wood_base, wood_dark)
# Right (x=0, y=42, w=8, h=5)
paint_rect(0, 42, 8, 5, wood_base, wood_dark)
# Front (x=8, y=42, w=4, h=5)
paint_rect(8, 42, 4, 5, wood_base, wood_dark)
# Left (x=12, y=42, w=8, h=5)
paint_rect(12, 42, 8, 5, wood_base, wood_dark)
# Back (x=20, y=42, w=4, h=5)
paint_rect(20, 42, 4, 5, wood_base, wood_dark)

# Add iron latch to the front face (x=8, y=42, w=4, h=5)
# Latch at center top of front face
img.putpixel((9, 43), iron_dark)
img.putpixel((10, 43), iron_dark)
img.putpixel((9, 44), iron)
img.putpixel((10, 44), iron)

# Add iron corners to front and back
for x in [8, 11, 20, 23]:
    img.putpixel((x, 42), iron_dark)
    img.putpixel((x, 46), iron_dark)

img.save(path)
print("Updated chest texture!")
