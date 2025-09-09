@echo off 
echo Compiling Island Simulation... 
javac -d out -cp . island/*.java island/entities/*.java island/entities/plants/*.java island/entities/animals/herbivore/*.java island/entities/animals/predator/*.java island/multithreading/*.java 
echo. 
echo Running Island Simulation... 
java -cp out island.Main 
pause 

