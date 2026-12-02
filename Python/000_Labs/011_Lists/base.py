import random
jokes = [
    "Why don't scientists trust atoms? Because they make up everything!",
    "I can't believe I got fired from the calendar factory all I did was take a day off!",
    "I used to think I was indecisive, but now I'm not too sure.",
    "I have an inferiority complex, but it's not a very good one",
    "I'd tell you my autumn joke, but you probably wouldn't fall for it.",
]
random_index = random.randint(0, len(jokes)-1)
print(jokes[random_index])