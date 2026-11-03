
# JADE Installation

Since the remote repository can cause issues, install JADE into your local repository from the JAR. After ensuring you have maven installed and included in your environment's PATH, run the following command, exectued from the repository root:

```sh
	mvn install:install-file \
  -Dfile=jade/lib/jade.jar \
  -DgroupId=com.tilab.jade -DartifactId=jade \
  -Dversion=4.6.0 -Dpackaging=jar
```

The rest should work out as is.


# Test

- Configurer la variable d'environnement pour JADE
- Lancer le MainContainer avec la ligne de commande
- Lancer un SimpleContainer
