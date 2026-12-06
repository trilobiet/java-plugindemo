package com.trilobiet.pluginproject;

import java.io.File;
import java.io.UncheckedIOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class StrategyClassLoader extends URLClassLoader {
	
	// One 'singleton' implementation (lazy) per class type
	private static final Map<ClassLoader,StrategyClassLoader> instances = new HashMap<>();
	
	// Private constructor
	private StrategyClassLoader(ClassLoader cl) {
		
		super(getPluginUrls(), cl);
	}

    public static synchronized StrategyClassLoader getInstance(ClassLoader cl) {

    	if (!instances.containsKey(cl))	instances.put(cl, new StrategyClassLoader(cl));

    	return instances.get(cl); 
    }	
    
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
			}).toArray(URL[]::new);
		}
		
		// for (URL url: urls) System.out.println(url);

		return urls;
	}
	
	
	/*
	 * Find the location of this classes' jar, then append "/plugins"  
	 */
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

