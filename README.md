# Data-for-Social-Good-Project
## Introduction
Software engineers develop programs to work with data and provide information to a user. Each user has different needs based on the information they are looking for from data. Your goal is to create a data analysis program for your user that stores and analyzes data to provide the information they need.
## Requirements
Use your knowledge of object-oriented programming, one-dimensional (1D) arrays, and algorithms to create your data analysis program:
- **Write a class** – Write a class to represent your user or business and store and analyze their data with no-argument and parameterized constructors.
- **Create at least two 1D arrays** – Create at least two 1D arrays to store the data that your user needs information about.
- **Write a method** – Write a method that finds or manipulates the elements in a 1D array to provide the information your user needs.
- **Implement a toString() method** – Write a toString() method that returns general information about the data (for example, number of values in the dataset).
- **Document your code** – Use comments to explain the purpose of the methods and code segments and note any preconditions and postconditions.

## User Story 

> As an Roblox Enthusiast, <br> 
> I want to analyze the top Roblox games, <br> 
> so that I can find the most popular game that is played.

## Dataset 

Dataset: https://www.kaggle.com/datasets/jansenccruz/roblox-dataset 
- **Game Name** (String) - name of the games 
- **Likes** (int) - number of likes for people who have played tha game

## UML Diagram 

![alt text](Screenshot_19-11-2025_22329_docs.google.com.jpeg)) 

## Description 

As a passionate Roblox enthusiast, I created a Java program that analyzes real Roblox game data to determine which titles are the most popular. I built a UserStory class that loads game names and their like counts from external text files, storing them in arrays for efficient processing. Using a classic max-search algorithm, my code scans through the like data to pinpoint the game with the highest number of likes. The final output generates a clean report showing every game and proudly identifies the single most-liked Roblox game in the dataset.