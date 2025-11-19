package UtilMio;



import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Arrays;
import java.util.Objects;

public class ListaSimple<T> implements List<T> {

    private static class Nodo<E> {
        E dato;
        Nodo<E> sgt;

        Nodo(E d) {
            this.dato = d;
        }
    }

    private Nodo<T> cab;
    private Nodo<T> cola;
    private int tam;

    @Override
    public int size() {
        return tam;
    }

    @Override
    public boolean isEmpty() {
        return tam == 0;
    }

    @Override
    public boolean add(T elemento) {
        Nodo<T> n = new Nodo<>(elemento);
        if (cab == null) {
            cab = cola = n;
        } else {
            cola.sgt = n;
            cola = n;
        }
        tam++;
        return true;
    }

    @Override
    public void add(int index, T element) {
        if (index < 0 || index > tam) {
            throw new IndexOutOfBoundsException();
        }

        Nodo<T> nuevo = new Nodo<>(element);
        if (index == 0) {
            nuevo.sgt = cab;
            cab = nuevo;
            if (tam == 0) cola = nuevo;
        } else {
            Nodo<T> cur = cab;
            for (int i = 0; i < index - 1; i++) {
                cur = cur.sgt;
            }
            nuevo.sgt = cur.sgt;
            cur.sgt = nuevo;
            if (nuevo.sgt == null) cola = nuevo;
        }
        tam++;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= tam) {
            throw new IndexOutOfBoundsException();
        }
        Nodo<T> cur = cab;
        for (int i = 0; i < index; i++) {
            cur = cur.sgt;
        }
        return cur.dato;
    }

    @Override
    public T set(int index, T element) {
        if (index < 0 || index >= tam) {
            throw new IndexOutOfBoundsException();
        }
        Nodo<T> cur = cab;
        for (int i = 0; i < index; i++) {
            cur = cur.sgt;
        }
        T old = cur.dato;
        cur.dato = element;
        return old;
    }

    @Override
    public T remove(int index) {
        if (index < 0 || index >= tam) {
            throw new IndexOutOfBoundsException();
        }

        T valor;

        if (index == 0) {
            valor = cab.dato;
            cab = cab.sgt;
            if (cab == null) cola = null;
        } else {
            Nodo<T> cur = cab;
            for (int i = 0; i < index - 1; i++) {
                cur = cur.sgt;
            }
            valor = cur.sgt.dato;
            cur.sgt = cur.sgt.sgt;
            if (cur.sgt == null) cola = cur;
        }

        tam--;
        return valor;
    }

    @Override
    public boolean remove(Object o) {
        if (cab == null) return false;

        if (Objects.equals(cab.dato, o)) {
            cab = cab.sgt;
            if (cab == null) cola = null;
            tam--;
            return true;
        }

        Nodo<T> cur = cab;
        while (cur.sgt != null) {
            if (Objects.equals(cur.sgt.dato, o)) {
                cur.sgt = cur.sgt.sgt;
                if (cur.sgt == null) cola = cur;
                tam--;
                return true;
            }
            cur = cur.sgt;
        }
        return false;
    }

    @Override
    public void clear() {
        cab = cola = null;
        tam = 0;
    }

    @Override
    public boolean contains(Object o) {
        for (T x : this) {
            if (Objects.equals(x, o)) return true;
        }
        return false;
    }

    @Override
    public int indexOf(Object o) {
        int pos = 0;
        for (T x : this) {
            if (Objects.equals(x, o)) return pos;
            pos++;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        int pos = 0;
        int last = -1;
        for (T x : this) {
            if (Objects.equals(x, o)) last = pos;
            pos++;
        }
        return last;
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Nodo<T> actual = cab;
            Nodo<T> anterior = null;

            @Override
            public boolean hasNext() {
                return actual != null;
            }

            @Override
            public T next() {
                if (actual == null) throw new NoSuchElementException();
                T val = actual.dato;
                anterior = actual;
                actual = actual.sgt;
                return val;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException("Not supported.");
            }
        };
    }

    @Override
    public Object[] toArray() {
        Object[] arr = new Object[tam];
        int i = 0;
        for (T x : this) arr[i++] = x;
        return arr;
    }

    @Override
    public <E> E[] toArray(E[] a) {
        if (a.length < tam) a = Arrays.copyOf(a, tam);
        int i = 0;
        for (T x : this) {
            @SuppressWarnings("unchecked")
            E e = (E) x;
            a[i++] = e;
        }
        return a;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object o : c)
            if (!contains(o)) return false;
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends T> c) {
        boolean changed = false;
        for (T e : c) {
            add(e);
            changed = true;
        }
        return changed;
    }

    @Override
    public boolean addAll(int index, Collection<? extends T> c) {
        int i = index;
        for (T e : c) add(i++, e);
        return true;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for (Object o : c) {
            while (remove(o)) changed = true;
        }
        return changed;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<T> it = iterator();
        while (it.hasNext()) {
            T x = it.next();
            if (!c.contains(x)) {
                remove(x);
                changed = true;
            }
        }
        return changed;
    }

    // Métodos avanzados no requeridos académicamente
    @Override
    public ListIterator<T> listIterator() {
        throw new UnsupportedOperationException("listIterator no soportado.");
    }

    @Override
    public ListIterator<T> listIterator(int index) {
        throw new UnsupportedOperationException("listIterator(index) no soportado.");
    }

    @Override
    public List<T> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("subList no soportado.");
    }
}
