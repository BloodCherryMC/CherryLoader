package com.bloodcherry.loader;

import com.bloodcherry.api.CherryMod;
import com.google.gson.*;
import java.io.*;
import java.net.*;
import java.util.jar.*;

public class CherryLoader {
    public static void main(String[] args) throws Exception {
        System.out.println("[CherryLoader] v0.1 | Java " + System.getProperty("java.version"));
        File mods = new File("mods");
        if (!mods.exists()) mods.mkdirs();
        File[] jars = mods.listFiles((d, n) -> n.endsWith(".jar"));
        if (jars == null || jars.length == 0) {
            System.out.println("[CherryLoader] No mods found");
            return;
        }
        for (File jar : jars) loadMod(jar);
    }

    static void loadMod(File jar) throws Exception {
        JarFile jf = new JarFile(jar);
        JarEntry entry = jf.getJarEntry("cherry.mod.json");
        if (entry == null) {
            System.out.println("[CherryLoader] Skipping " + jar.getName() + ", no cherry.mod.json");
            return;
        }
        JsonObject json = new JsonParser().parse(
                new InputStreamReader(jf.getInputStream(entry))).getAsJsonObject();
        String id = json.get("id").getAsString();
        String main = json.get("entrypoint").getAsString();
        System.out.println("[CherryLoader] Loading " + id);

        URLClassLoader cl = new URLClassLoader(
                new URL[]{jar.toURI().toURL()},
                CherryLoader.class.getClassLoader());
        CherryMod mod = (CherryMod) Class.forName(main, true, cl).newInstance();
        mod.onInitialize();
    }
}