package com.KarKatamari;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class KarKatamariPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(KarKatamariPlugin.class);
		RuneLite.main(args);
	}
}