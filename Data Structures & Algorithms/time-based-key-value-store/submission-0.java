class TimeMap {
    HashMap<String, TreeMap<Integer, String>> hash;

    public TimeMap() {
        hash = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(hash.containsKey(key))
        {
            TreeMap<Integer, String> newMap = hash.get(key);
            newMap.put(timestamp, value);
        }
        else
        {
            TreeMap<Integer, String> newMap = new TreeMap<>();
            newMap.put(timestamp, value);
            hash.put(key, newMap);
        }
    }
    
    public String get(String key, int timestamp) {
        if(hash.containsKey(key))
        {
            TreeMap<Integer, String> tree = hash.get(key);
            Map.Entry<Integer, String> entry = tree.floorEntry(timestamp);
            if(entry != null)
            {
                return entry.getValue();
            }
        }
        return "";
    }
}
