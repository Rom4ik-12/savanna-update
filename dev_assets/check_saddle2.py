from PIL import Image
path = "/mnt/win_g/Projects/Minecraft/savanna-update/src/main/resources/assets/savanna_update/textures/entity/ostrich_saddle.png"
img = Image.open(path).convert("RGBA")
pixels = img.load()
for y in range(20, 28):
    row = []
    for x in range(38, 41):
        row.append(str(pixels[x,y]))
    print(f"y={y}: " + " | ".join(row))
