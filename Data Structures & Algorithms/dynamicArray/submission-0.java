class DynamicArray {
    private int size;
    private int capacity;
    private int[] arr;

    public DynamicArray(int capacity) {
        this.size = 0;
        this.capacity = capacity;
        this.arr = new int[capacity];
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        if (size == capacity) {
            resize();
        }
        arr[size] = n;
        size++;
    }

    public int popback() {
        size--;
        return arr[size];
    }

    private void resize() {
        this.capacity = 2 * capacity;
        int[] newArr = new int[this.capacity];

        for (int i = 0; i < this.size; i++) {
            newArr[i] = arr[i];
        }

        this.arr = newArr;
    }

    public int getSize() {
        return this.size;
    }

    public int getCapacity() {
        return capacity;
    }
}
