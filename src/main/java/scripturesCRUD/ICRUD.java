package scripturesCRUD;

public interface ICRUD {
        public int add(String text);
        public int update(Object obj);
        public int delete(Object obj);
}
