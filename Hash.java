import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

public class Hash {
 
    int INDEX;
    private HNode[] hash = new HNode[5];
    private Object []hash2;
    private int size = 5;
    private int counter = 0;
    private int value;
    private int status;
    int numElements;
    public Hash() {
        initialization();
        status=0;
        value=0;
    }

    public Hash(int l) {
        super();
        hash2 = new Object[l];
        for(int i=0;i<l;i++) {
            hash2[i] = new Hash();
        }
        hash2[l-1] = new Hash();
    }
    long hash1(String key, int hashSize) {
        int hashVal = 0, i = 0;

        while (i != key.length())
            hashVal += key.charAt(i++);
        return (hashVal % hashSize);
    }
    long hash2(String key, int hashSize) {
        return ((key.charAt(0) + 27 * key.charAt(1) + 729 * key.charAt(2)) % hashSize);
    }

    long hash(String key, int hashSize) {
        int hashVal = 0, i = 0;
        while (i != key.length())
            hashVal = (hashVal << 5) + key.charAt(i++);
        return (hashVal % hashSize);
    }



    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }


    public HNode get(int index) {
        return hash[index];
    }

    public void insert(Object data) {
        int j = hash(data);
        hash[j] = new HNode(data);
        hash[j].setState('F');
        counter++;
        if (counter >= size / 2)
            rehash(getNextPrime(2 * size));

    }

    private int getNextPrime(int x) {
        while (true) {
            if (isPrime(x))
                break;
            x++;
        }
        return x;
    }


    private void rehash(int newSize) {
        HNode[] h = hash;
        hash = new HNode[newSize];
        initialization();
        counter = 0;
        size = newSize;
        for (int i = 0; i < h.length; i++) {
            if (h[i].getState() == 'F')
                insert(h[i].getData());
        }

    }

    public Object delete(Object data) {
        int j = search(data);
        if (j != -1) {
            counter--;
            hash[j].setState('D');
            if (counter <= size / 4)
                rehash(getPrevPrime(size / 2));

            return data;
        } else
            return null;
    }

    private int getPrevPrime(int x) {
        while (true) {
            if (isPrime(x))
                break;
            if (x < 3) {
                x = 3;
                break;
            }
            x--;
        }

        return x;
    }

    public int search(Object data) {
        int h = data.hashCode(), j = 1, i = h % hash.length, index = -1;
        while (hash[i].isFull()) {
            if (hash[i].getData() == data) {
                index = i;
                break;
            }
            i = (h + (int) Math.pow(j, 2)) % hash.length;
            j++;
        }
        return index;
    }

    private void initialization() {
        for (int i = 0; i < hash.length; i++) {
            hash[i] = new HNode();
        }
    }

    private int hash(Object data) {
        int h = data.hashCode(), j = 1, i = h % hash.length;
        while (hash[i].isFull()) {
            i = (h + (int) Math.pow(j, 2)) % hash.length;
            j++;
        }
        return i;
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (HNode thNode : hash) {
            if (thNode.getState() != 'D')
                s.append(thNode).append("\n");
            else
                s.append("null\n");
        }
        return s.toString();
    }




    public Object[] getHash() {
        return hash;
    }
    public void setHash(Object[] hash2) {
        this.hash2 = hash2;
    }



    int print(int data) {
        for(int i=0;i<=hash2.length;i++) {
            if(((Hash) hash2[i]).getValue()==data)
                return i;
        }
        return data;
    }


    int has(int k) {
        return k%hash2.length;
    }
    int h(int i, int input ) {
        return (has(input) + i)% hash2.length;
    }
    public void delete2(int data) {
        for(int i=0;i<=hash2.length;i++) {
            int index=h(i,data);
            if(((Hash) hash2[index]).getStatus()==1) {
                if(((Hash) hash2[index]).getValue()==data) {
                    ((Hash) hash2[index]).setValue(0);
                    ((Hash) hash2[index]).setStatus(2);
                }
            }}

    }
    public int search(int data) {
        int index=has(data);
        for(int i=index;i<=hash2.length;i++) {

            index=h(i,data);
            if(((Hash) hash2[index]).getStatus()==1) {

                if(((Hash) hash2[index]).getValue()==data) {
                    return index;
                }}
        }
        return 0;
    }


    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Hash(int value, int status) {
        super();
        this.value = value;
        this.status = status;
    }

    Hash[] hash3;



    private boolean isHalfFull() {
        int numElements = 0;
        for (int i = 0; i < hash3.length; i++) {
            if (hash3[i].getStatus() == 1) {
                numElements++;
            }
        }
        return numElements >= hash3.length / 2;
    }
    public int hNew(int data, int newSize) {
        return data%newSize;
    }
    private void rehash2() {
        int newSize = findNextPrime(hash3.length * 2);
        Hash[] oldHash = hash3;
        hash3= new Hash[newSize];
        size = newSize;

        for (int i = 0; i < newSize; i++) {
            hash3[i] = new Hash();
        }

        for (Hash entry : oldHash) {
            if (entry.getStatus() == 1) {
                insert2(entry.getValue());
            }
        }
    }

    public void insert2(int data) {
        if (isHalfFull()) {
            rehash2();
        }
        int index = h1(data);
        int stepSize = h2(data);

        while (hash3[index].getStatus() == 1) {
            index = (index + stepSize) % hash3.length;
        }

        hash3[index].setValue(data);
        hash3[index].setStatus(1);
        numElements++;
    }

    public int print2(int data) {
        for (int i = 0; i < hash3.length; i++) {
            if (hash3[i].getValue() == data && hash3[i].getStatus() == 1) {
                return i;
            }
        }
        return -1; // Not found
    }

    public int h1(int k) {
        return k % hash3.length;
    }

    public int h2(int k) {
        int r = findLargestPrime(hash3.length);
        if (r != -1) {
            return r - (k % r);
        }
        return 1; // Fallback step size if no prime is found
    }

    static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); ++i) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    static int findLargestPrime(int num) {
        for (int i = num - 1; i >= 2; --i) {
            if (isPrime(i)) {
                return i;
            }
        }
        return -1; // No prime number found
    }

    static int findNextPrime(int num) {
        while (!isPrime(num)) {
            num++;
        }
        return num;
    }
    public void readdate() throws IOException {
        try (DataInputStream input = new DataInputStream(new FileInputStream("data.csv"))) {
            input.readLine();
            String line = input.readLine();
            while (line != null) {
                if (line.split(",") == null) {
                    line = " ";
                } else {
                    String[] martyrList = line.split(",");
                    Martyr martyr = new Martyr(martyrList[0], martyrList[1], martyrList[2], martyrList[3], martyrList[4], martyrList[5]);
                    this.insert(martyrList[1]);
                    line = input.readLine();
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }


}
