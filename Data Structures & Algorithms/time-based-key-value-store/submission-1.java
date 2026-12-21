
class TimeMap {

    private static class TimeValue {
        final int timestamp;
        final String value;

        TimeValue(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<TimeValue>> store;

    public TimeMap() {
        this.store = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>())
             .add(new TimeValue(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<TimeValue> entries = store.get(key);
        if (entries == null || entries.isEmpty()) {
            return "";
        }

        int left = 0;
        int right = entries.size() - 1;
        String result = "";

        while (left <= right) {
            int mid = left + (right - left) / 2;
            TimeValue current = entries.get(mid);

            if (current.timestamp <= timestamp) {
                result = current.value;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}