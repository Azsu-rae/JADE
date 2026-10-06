

.PHONY: run mvn

run:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/BookBuyerAgent.java

mvn:
	mvn compile exec:java \
        -Dexec.mainClass=jade.Boot \
        -Dexec.args="-gui -agents buyer:BookBuyerAgent"
