from PIL import Image

# Vanilla chest normal.png is at assets/minecraft/textures/entity/chest/normal.png
chest = Image.open("assets/minecraft/textures/entity/chest/normal.png").convert("RGBA")

# We want to map it to a 4x5x8 box at UV (64, 0)
# A 4x5x8 box expects:
# Top: x=64+8=72, y=0, w=4, h=8
# Bottom: x=72+4=76, y=0, w=4, h=8
# Right: x=64, y=8, w=8, h=5
# Front: x=72, y=8, w=4, h=5
# Left: x=76, y=8, w=8, h=5
# Back: x=84, y=8, w=4, h=5

path = "src/main/resources/assets/savanna_update/textures/entity/ostrich.png"
out = Image.open(path).convert("RGBA")

# Extract vanilla faces
# Vanilla base top: x=14, y=19, w=14, h=14
v_top = chest.crop((14, 19, 14+14, 19+14)).resize((4, 8), Image.NEAREST)
out.paste(v_top, (72, 0))

# Vanilla base bottom: x=28, y=19, w=14, h=14
v_bottom = chest.crop((28, 19, 28+14, 19+14)).resize((4, 8), Image.NEAREST)
out.paste(v_bottom, (76, 0))

# Vanilla base right: x=0, y=33, w=14, h=10
v_right = chest.crop((0, 33, 0+14, 33+10)).resize((8, 5), Image.NEAREST)
out.paste(v_right, (64, 8))

# Vanilla base front: x=14, y=33, w=14, h=10
v_front = chest.crop((14, 33, 14+14, 33+10)).resize((4, 5), Image.NEAREST)

# Vanilla latch front: x=1, y=1, w=2, h=4 (wait, latch is at 0,0?)
# Actually latch is at 0,0 in vanilla. Let's just use the front of the lid with the latch.
# Lid front: x=14, y=14, w=14, h=5
# Latch front: x=1, y=1, w=2, h=4 at the top.
# Let's just crop a good front image from a screenshot or let's use the front of the chest!
v_front_base = chest.crop((14, 33, 14+14, 33+10))
v_front_lid = chest.crop((14, 14, 14+14, 14+5))
v_front_full = Image.new("RGBA", (14, 15))
v_front_full.paste(v_front_lid, (0, 0))
v_front_full.paste(v_front_base, (0, 5))
# Latch front is at x=43, y=1, w=2, h=4 (wait, where is latch?)
# Let's just draw the latch on the resized front.
v_front_resized = v_front_full.resize((4, 5), Image.NEAREST)
out.paste(v_front_resized, (72, 8))

# Draw latch manually (2x2 gray)
for x in range(73, 75):
    for y in range(9, 11):
        out.putpixel((x, y), (200, 200, 200, 255))
    out.putpixel((73, 11), (120, 120, 120, 255))
    out.putpixel((74, 11), (120, 120, 120, 255))

# Vanilla base left: x=28, y=33, w=14, h=10
v_left = chest.crop((28, 33, 28+14, 33+10)).resize((8, 5), Image.NEAREST)
out.paste(v_left, (76, 8))

# Vanilla base back: x=42, y=33, w=14, h=10
v_back = chest.crop((42, 33, 42+14, 33+10)).resize((4, 5), Image.NEAREST)
out.paste(v_back, (84, 8))

out.save(path)
print("Updated Ostrich chest texture mappings precisely!")
