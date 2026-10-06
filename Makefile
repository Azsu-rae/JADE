

.PHONY: run mvn jade-install

run:
	mkdir -p ./bin
	javac -cp "jade/lib/jade.jar" -d bin/ src/main/java/app/BookBuyerAgent.java src/main/java/Main.java
	java -cp "jade/lib/jade.jar:./bin/" Main

container:
	java -cp ./jade/lib/jade.jar jade.Boot -gui

jade-install:
	mvn install:install-file \
  -Dfile=jade/lib/jade.jar \
  -DgroupId=com.tilab.jade -DartifactId=jade \
  -Dversion=4.6.0 -Dpackaging=jar

mvn:
	mvn compile exec:java \
        -Dexec.mainClass=jade.Boot \
        -Dexec.args="-gui -agents buyer:BookBuyerAgent"
