package lunartools.sqlrepeatabler.infrastructure.config;

import java.util.HashMap;
import java.util.Map;

public enum SaveFolderOption {
	LAST_OPEN(	"lastopen",	"Last Open Directory"),
	LAST_SAVE(	"lastsave",	"Last Save Directory");

	private final String label;
	private final String key;
	private static final Map<String, SaveFolderOption> BY_KEY = new HashMap<>();

	SaveFolderOption(String key,String label) {
		this.key = key;
		this.label = label;
	}

	static {
		for (SaveFolderOption s : values()) {
			BY_KEY.put(s.key, s);
		}
	}

	public String getKey() {
		return key;
	}

	public String getLabel() {
		return label;
	}

	public static SaveFolderOption fromKey(String key) {
		return BY_KEY.get(key);
	}
}

