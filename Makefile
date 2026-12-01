

.PHONY: run mvn container fx

SMAMain:
	mkdir -p ./bin
	javac -cp "lib/jade.jar" -d bin/ src/main/java/container/SMAMainContainer.java
	java -cp "lib/jade.jar:./bin/" container.SMAMainContainer

consumerContainer:
	mkdir -p ./bin
	javac -cp "lib/jade.jar" -d bin/ src/main/java/container/ConsumerContainer.java src/main/java/agent/ConsumerAgent.java src/main/java/agent/ConsumerAgent1.java
	java -cp "lib/jade.jar:./bin/" container.ConsumerContainer

CalculatorContainer:
	mkdir -p ./bin
	javac -cp "lib/jade.jar" -d bin/ src/main/java/container/CalculatorContainer.java src/main/java/agent/BehAgent.java
	java -cp "lib/jade.jar:./bin/" container.CalculatorContainer

consumerAgent:
	mkdir -p ./bin
	javac -cp "lib/jade.jar" -d bin/ src/main/java/agent/BookBuyerAgent.java
	java -cp "lib/jade.jar:./bin/" jade.Boot -agents buyer:BookBuyerAgent

Simple:
	mkdir -p ./bin
	# javac -cp "lib/jade.jar" -d bin/ src/main/java/agent/BookBuyerAgent.java src/main/java/Main.java
	javac -cp "lib/jade.jar" -d bin/ src/main/java/container/SimpleContainer.java
	java -cp "lib/jade.jar:./bin/" container.SimpleContainer

container:
	java -cp ./lib/jade.jar jade.Boot -gui

mvn:
	mvn compile exec:java \
        -Dexec.mainClass=jade.Boot \
        -Dexec.args="-gui -agents buyer:BookBuyerAgent"

fx:
	mkdir -p ./bin
	java --module-path $$PATH_TO_FX --add-modules javafx.controls -cp "lib/jade.jar" src/main/java/Main.java
