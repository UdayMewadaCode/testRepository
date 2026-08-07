package FULCRUM;

public final class ImmutableTest {
private final int id;
private final String  name;

    public ImmutableTest(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "ImmutableTest{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
