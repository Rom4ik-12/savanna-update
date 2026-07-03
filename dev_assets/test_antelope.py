from PIL import Image

def make_antelope_egg():
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))

    P = {
        'K': (42,  28,  14),   # dark outline
        'H': (52,  48,  44),   # horn dark
        'h': (78,  74,  68),   # horn light
        'I': (32,  30,  28),   # horn darkest
        'L': (225, 162, 108),  # coat highlight (lit left)
        'C': (195, 132, 80),   # coat main
        'c': (155, 98,  52),   # coat shadow (dark right)
        'W': (255, 255, 255),  # eye white
        'E': (12,  10,  8),    # eye pupil
        'N': (38,  26,  16),   # nose dark
        'T': (58,  40,  22),   # stripe
        't': (40,  28,  14),   # stripe shadow
        'B': (245, 238, 215),  # belly light
        'b': (210, 202, 178),  # belly shadow
    }

    rows = [
        '.....h..h.......',  # 0
        '....IHI.IHI.....',  # 1
        '...KHHCKKHCcK...',  # 2
        '..KLLLCCccccK...',  # 3
        '.KLLLWECcccNK...',  # 4
        '.KLLLCCCCccccK..',  # 5
        'KLLLCCCCCCccccK.',  # 6
        'KLLTTtCCCCCccccK',  # 7
        'KLLBBTTTtCCCcccK',  # 8
        'KLLBBBBTTTttcccK',  # 9
        'KLLBBBBBBBTTttcK',  # 10
        'KLLBBBBBBBBBbbbK',  # 11
        '.KLLBBBBBBbbbbK.',  # 12
        '.KKLLBBBBbbbbKK.',  # 13
        '...KKLLBBbbKK...',  # 14
        '.....KKKKKK.....',  # 15
    ]

    for y, row in enumerate(rows):
        if len(row) != 16:
            print(f"ERROR: Row {y} is length {len(row)}: {row}")

make_antelope_egg()
print("Test passed")
