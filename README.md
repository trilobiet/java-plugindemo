
# Java Plugin Project

## Java demo project to demonstrate a setup to dynamically load Strategy plugins from external jars in a main application.

This plugin-based setup is ideal for deploying an application for multiple customers, each with their own business rules. Customer-specific business rules are isolated into Strategy implementations that conform to a shared interface in the core application. Selecting the applicable strategy at runtime then enables the same application to serve different customers. 

By dynamically scanning an external directory for strategy implementations at runtime, the core application remains completely decoupled from those implementations. 

This setup allows you to add, update, or swap new features simply by dropping JAR files into a folder without recompiling or repackaging the main codebase. 

## Code Organization

This project is structured as a multi-module maven project containing two sub-projects:

- `plugin-project-main`: the main application loading the strategy plugins and generating output;
- `plugin-project-plugins`: the strategy implementation plugins.
    
Project structure:    

    java-plugin-project/
    ├── pom.xml                   <-- parent POM (packaging: pom)
    ├── plugin-project-main/
    │   └── pom.xml               <-- child POM for main application (jar)
    └── plugin-project-plugins/
        └── pom.xml               <-- child POM for plugin(s) (jar)
        

Strategy plugin development is completely disconnected from main application development. However, the plugins need the main application's interface definition `FormattingStrategy` so it must be available as a *provided* dependency:

    <dependency>
        <!-- add the main app because it contains interfaces and helper classes for the plugins -->
        <groupId>com.trilobiet.pluginproject</groupId>
        <artifactId>plugin-project-main</artifactId>
        <version>1.0.0</version>
        <!-- provided because we don't need it in our plugins jar -->
        <scope>provided</scope>
    </dependency>
    


## Building the project

To build the entire suite (main application + plugins) run `mvn clean package` on the master pom. 

The main application will be packaged in `./app/target/plugin-project-main-1.0.0.jar`
The plugins will be packaged in `plugins/target/plugin-project-plugins-1.0.0`
    
    
## Running the demo    

 Plugin jars can contain 1..n FormattingStrategy implementations.    
 Plugin jars must be placed in a directory `plugins` next to the main application jar:
    
    root_folder/
    ├── plugin-project-main-1.0.0.jar
    └── plugins/
        ├── plugin-project-plugins-1.0.0.jar
        ├── another-set-of-plugins.jar
        └── more-plugins.jar
 
 To get a help text including a list of encountered Strategy implementations run the main app without arguments:
 
     java -jar plugin-project-main-1.0.0.jar
      
 Running with arguments [strategy name] [text]:
 
     java -jar plugin-project-main-1.0.0.jar UnderlineStrategy "Lorem ipsum dolor sit amet"
     
 
## Running from an IDE

Since in the multi-module project setup the two projects sit next to each other, there is no `plugins` directory to read the plugins from when running the main app. To be able to run the main app from an IDE and load the strategies from the plugins project, add the latter as a runtime dependency in the main app runtime configuration.

  
 
 
 