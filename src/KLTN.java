import java.util.Comparator;

public class KLTN<T, V> implements Comparable<KLTN<T, ?>> {
    private String topic;
    private T student;
    private V advisor;

    public KLTN(String topic, T student, V advisor) {
        this.topic = topic;
        this.student = student;
        this.advisor = advisor;
    }

    public String getTopic() {
        return topic;
    }

    @Override
    public int compareTo(KLTN<T, ?> other) {
        char c1 = Character.toUpperCase(this.topic.charAt(0));
        char c2 = Character.toUpperCase(other.topic.charAt(0));
        return Character.compare(c1, c2);
    }

    @Override
    public String toString() {
        return "Đề tài:" + topic + " | SV: " + student + " | NHD: " + advisor;
    }
}
