package com.trilobiet.pluginproject;

import java.io.File;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Arrays;

/**
 * Singleton URLClassLoader that dynamically loads strategy classes from
 * JAR files located in a directory './plugins'.
 */
public final class StrategyClassLoader extends URLClassLoader {
	
	private static StrategyClassLoader INSTANCE;

	// Private constructor
	private StrategyClassLoader() {

		super(getPluginUrls(), StrategyClassLoader.class.getClassLoader());
	}

	/**
	 * Returns the thread-safe singleton instance of {@link StrategyClassLoader}.
	 *
	 * @return the singleton instance
	 */
	public static synchronized StrategyClassLoader getInstance() {
		
		if (INSTANCE == null) INSTANCE = new StrategyClassLoader();
		return INSTANCE;
	}
    
    // Scan the plugins directory for .jar files 
    // then convert their file paths  into an array of URL objects 
    // so URLClassLoader can load these classes. 
	private static URL[] getPluginUrls() {
		
		File pluginDir = getPluginDir();
		File[] jarFiles = pluginDir.listFiles(
			(dir, filename) -> filename.toLowerCase().endsWith(".jar")
		);
		URL[] urls = new URL[0]; // default empty (when running from IDE there is no jar)
		
		if (jarFiles != null) {
			
			urls = Arrays.stream(jarFiles).map(file -> {
				try {
					return file.toURI().toURL();
				} catch (MalformedURLException e) {
					throw new UncheckedIOException(e);
				}
			})
			.toArray(size -> new URL[size]);
		}
		
		// for (URL url: urls) System.out.println(url);

		return urls;
	}
	
	
	// Find the location of this classes' jar, then append "/plugins"  
	private static File getPluginDir() {

		try {
			File jarFile = new File( StrategyClassLoader.class
				.getProtectionDomain().getCodeSource().getLocation().toURI());

			return new File(jarFile.getParentFile(), "plugins");
			
		} catch (URISyntaxException e) {
			
			throw new IllegalStateException("Could not determine JAR directory", e);
		}
	}	
	
}

