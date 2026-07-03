from PIL import Image

path = "/mnt/win_g/Projects/Minecraft/savanna-update/src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
img = Image.open(path).convert("RGBA")
pixels = img.load()

# We want to replace the black pixels inside the chest top face with the border wood color
wood_color = (149, 108, 46, 255)

# The top face is x=72 to 75, y=0 to 7
for x in range(73, 75):
    for y in range(1, 7):
        pixels[x, y] = wood_color

img.save(path)
print("Fixed actual chest top face")
