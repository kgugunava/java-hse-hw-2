package com.example.fenwick;

public class FenwickTree {
    private int[] tree;
    private int n;

    public FenwickTree() {
        this.n = 0;
        this.tree = new int[0];
    }

    public void build(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("массив не может быть null");
        }
        this.n = arr.length;
        this.tree = new int[n];

        for (int i = 0; i < n; i++) {
            update(i, arr[i]);
        }
    }

    public void update(int index, int delta) {
        ensureBuilt();
        checkIndex(index);
        for (int i = index; i < n; i = (i | (i + 1)))
            tree[i] += delta;
    }

    public int prefixSum(int index) {
        ensureBuilt();
        if (index < 0) {
            return 0; // удобно для реализации rangeSum
        }
        if (index >= this.n) {
            throw new IllegalArgumentException("index должен быть в диапазоне [0..n-1]");
        }

        int res = 0;
        for (int r = index; r >= 0; r = (r & (r + 1)) - 1)
            res += this.tree[r];

        return res;
    }

    public int rangeSum(int left, int right) {
        ensureBuilt();
        if (left > right) {
            throw new IllegalArgumentException("left должен быть ≤ right");
        }
        if (left < 0 || right >= n) {
            throw new IllegalArgumentException("индексы должны находиться в диапазоне [0..n-1]");
        }
        return prefixSum(right) - prefixSum(left - 1);
    }

    public void printTree() {
        for(int i = 0; i < this.n; i++) {
            System.out.println(this.tree[i]);
        }
    }

    private void ensureBuilt() { // построено ли дерево до выполнения какойто операции
        if (tree == null || tree.length == 0) {
            throw new IllegalStateException("Дерево не построено. Вызовите build() перед использованием.");
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= n) {
            throw new IllegalArgumentException("индекс должен быть в диапазоне [0.." + (n - 1) + "]");
        }
    }

}