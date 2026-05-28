package genericity.demo3;

public interface tackle_data<T> {

    void add(T s);
    void remove(T s);
    void update(T s);
    T query(T s);
}
