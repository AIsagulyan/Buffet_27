line_length = int(input("Please enter line length:"))
orientation = input("Do you want a horizontal or vertical line?")
if orientation.strip().lower() == "vertical":
    for _ in range(line_length):
        print("*")
elif orientation.strip().lower() == "horizontal":
    print("*" * line_length)
else:
    print("Invalid choice. Please enter 'Vertical' or 'Horizontal'.")

