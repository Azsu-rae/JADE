

.PHONY: run mvn container

SMAMain:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/container/SMAMainContainer.java
	java -cp "jade/lib/jade.jar:./bin/" container.SMAMainContainer

consumerContainer:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/container/ConsumerContainer.java src/main/java/agent/ConsumerAgent.java src/main/java/agent/ConsumerAgent1.java
	java -cp "jade/lib/jade.jar:./bin/" container.ConsumerContainer

CalculatorContainer:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/container/CalculatorContainer.java src/main/java/agent/BehAgent.java
	java -cp "jade/lib/jade.jar:./bin/" container.CalculatorContainer

consumerAgent:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/agent/BookBuyerAgent.java
	java -cp "jade/lib/jade.jar:./bin/" jade.Boot -agents buyer:BookBuyerAgent

Simple:
	mkdir -p ./bin
	# javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/agent/BookBuyerAgent.java src/main/java/Main.java
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/container/SimpleContainer.java
	java -cp "jade/lib/jade.jar:./bin/" container.SimpleContainer

container:
	java -cp ./jade/lib/jade.jar jade.Boot -gui

mvn:
	mvn compile exec:java \
        -Dexec.mainClass=jade.Boot \
        -Dexec.args="-gui -agents buyer:BookBuyerAgent"
