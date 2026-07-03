from PIL import Image

path = "src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
img = Image.open(path).convert("RGBA")

# Draw chest at texOffs(0, 34)
# Chest is 4x5x8 -> (width=4, height=5, depth=8)
# texture layout:
# top/bottom: 4x8 -> x=8, y=34 for top, x=12, y=34 for bottom
# front/back/sides: 4x5, 8x5 -> x=0, y=42 ...
# Actually we can just draw generic wood colors on the area from y=34 to y=34+8+5=47, x=0 to x=28.
# Let's just draw some wood blocks.

wood = (139, 90, 43, 255)
dark_wood = (101, 67, 33, 255)
iron = (200, 200, 200, 255)

for y in range(34, 48):
    for x in range(0, 30):
        if x % 4 == 0 or y % 5 == 0:
            img.putpixel((x, y), dark_wood)
        else:
            img.putpixel((x, y), wood)

# Iron latch
img.putpixel((4, 43), iron)
img.putpixel((4, 44), iron)
img.putpixel((5, 43), iron)
img.putpixel((5, 44), iron)

img.save(path)
print("Updated ostrich texture with chest")
