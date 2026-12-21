import random

item_list = ["Rock", "Paper", "Scissor"]

while(True):
    
    user_choice = input("...To Exit Enter '0' To Play Game Enter Your Choice (Rock, Paper, Scissor)... ")
    user_choice = user_choice.title()
    comp_choice = random.choice(item_list)

    if(user_choice == comp_choice):
        print("It's a Draw")
    elif(user_choice == "Rock" and comp_choice == "Paper" ):
        print("Computer Wins!")
    elif(user_choice == "Paper" and comp_choice == "Scissor" ):
        print("Computer Wins!")
    elif(user_choice == "Scissor" and comp_choice == "Rock" ):
        print("Computer Wins!")
    elif(user_choice == "Scissor" and comp_choice == "Paper" ):
        print("You Win!")
    elif(user_choice == "Rock" and comp_choice == "Scissor" ):
        print("You Win!")
    elif(user_choice == "Paper" and comp_choice == "Rock" ):
        print("You Win!")
    elif(user_choice == "0"):
        print("Exited Succecfully...")
        break
    else:
        print("Invalid Input!")

        
    print(f"Your choice = {user_choice} and computer choice = {comp_choice}")