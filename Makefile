

.PHONY: run mvn

run:
	javac -cp "jade/lib/jade.jar" src/main/java/BookBuyerAgent.java

mvn:
	mvn compile exec:java \
        -Dexec.mainClass=jade.Boot \
        -Dexec.args="-gui -agents buyer:BookBuyerAgent"
