# My Personal Project - MapleVotes

## 1 - Introduction

MapleVotes is proposed to be a Canadian Federal election simulation application. The application will allow for the creation of a new election, creating and adding constituencies to make up the election and the creation of candidates which will be assigned to a constituencie. Each Candidate will be able to be associated with a political party or stay independent. The application will also allow for the creation of a voter and assigning them to a constituencie where they can vote for any candidate registered in that constituencie. Once the user has setup the election, they can simulate the election by individually going to each registered voter and voting, or they may use options to allow for bulk voting (to help speed up the voting) by inputting raw numbers or percentages of the registered voters each candidate in the constituencie received.

After the registered voters have finished voting, the user can simulate how many constituencies each political party won. The user can then simulate each winning candidate voting for a political party (confidence votes) and determine if a political party received a majority of the confidence votes to be the winner of the election. This application will be useful for anyone interested in Canadian politics that wants to simulate difference potential outcomes of the Federal election. This project is of particular interest to me due to the upcoming Federal election in fall of 2025, but also due to the likeliness of an early election.

## 2 - User Stories

- As a user, I want to be able to create a new election, and add it to my list of simulated elections and specify -
    - the election name (name will include the year)
    - total registered voters
    - total votes received 
    - list of constituencies.
    - list of political parties
    - party with confidence

- As a user, I want to be able to create and a new constituencie and add it to a list of constituencies in an election and specify -
    - constituencie name
    - geographic region
    - list of registered voters
    - returning officer
    - total votes received in constituencie
    - list of candidates
    - Winner of the constituencie

- As a user, I want to be able to add create a new candidate and add it to a list of candidates in a constituencie and specify -
    - candidate name
    - affiliated political party (or independent) 
    - total votes received for candidate
    - Winning status

- As a user I want to be able to create a political party and add it to a list of political partys in an election (independent will be grouped as a party but treated as individuals when counting election winner) and specify - 
    - list of candidates
    - number of winning candidates
    - total votes received for party
    - total confidence votes

- As a user, I want to be able to create a voter and add it to a list of voters in an election and specify -
    - voter name
    - voter registration status
    - geographic region
    - constituencie name
    - voting status

- As a user, I want to be able to create a returning officer and add it to a list of returning officers in an election and specify -
    - returning officer name
    - constituencie name
    - tiebreaker voting status

- As a user, I want to be able to select an election and view a list of the constituencies in that election.

- As a user, I want to be able to select a constituencie and view a list of the candidates in that constituencie.

- As a user, I want to be able to select a political party and view a list of the candidates in that political party.

- As a user, I want to be able to select an election and list all the constituencies in that election.

- As a user, I want to be able to select an constituencie and list all the candidates in that election.

- As a user, I want to be able to select an political party and list all the candidates in that political party.

- As a user, I want to be able to select an constituencie and list all the candidates in that election.

- As a user, I want to be able to select a voter and set their constituencie name based on their geographic region.

- As a user, I want to be able to select a voter and set their voter registration status to 'registered' or 'not registered'.

- As a user, I want to be able to select a voter and add them to a list of registered voters in a constituencie based on the voters constituencie name and their voter registration status

- As a user, I want to be able to select a voter with a status of registered and add 1 vote for a candidate from the list of candidates in the constituencie.

- As a user, I want to be able to select a constituencie and list all the candidates and their votes received in that constituencie.

- As a user, I want to be able to select constituencie and set the winner of that constituencie based on the candidate that receives the most votes (the rules for a tie vary depending on province but we will have the returning officer cast the decicing vote if that occurs)

- As a user, I want to be able to select a constituencie and set their returning officer.

- As a user, I want to be able to select a returning officer from a constituencie with a tied result and cast a vote for 1 of the tied candidates.

- As a user, I want to be able to select a political party and set the number of winning candidates based on the number of candidates from that party with a winning status of 'winner'.

- As a user, I want to be able to select an election and list all the partys and their number of winning candidates (independent candidates will be displayed based on candidate name)

- As a user, I want to be able to select a winning candidate and cast a 'confidence vote' for a political party.

- As a user, I want to be able to select an election and list all the political partys and the number of confidence votes received in that election.

- As a user, I want to be able to select an election and set the party with confidence (election winner) as the political party (or independent candidate) that received a majority of confidence votes or 'no party with confidence'
