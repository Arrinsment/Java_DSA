package 顺序表;


public class MyArrayList {

    private static final int MAX_CAPCITY = 100;
    private int[] elementData;
    private int size;

    public MyArrayList() {
        elementData = new int[MAX_CAPCITY];
        size = 0;
    }

    //------------------------1.往尾部去添加元素--------------------

    /**
     *
     * @param e 代表要去往尾部插入的元素
     * @return
     */
    public boolean add(int e) {
        if (size >= MAX_CAPCITY) {
            System.out.println("顺序表已经满了");
            return false;
        }
        elementData[size] = e;
        size++;
        return true;
    }

    //------------------------2.获取有效的元素数量-------------------
    public int size() {
        return size;
    }

    //------------------------3.去插入元素-------------------------
    /**
     *
     * @param index 表示要去插入位置的下标
     * @param e     表示想要要去插入元素的数据
     * @return true表示成功,false表示失败
     */

    public boolean add(int index, int e) {
        //[1,2,3,4]
        //下标的合法性:0<=index<=size()
        if (index < 0 || index > size()) {
            System.out.println("下标插入不合法");
            return false;
        }
        if (size >= MAX_CAPCITY) {
            System.out.println("顺序表已经满了");
            return false;
        }

        //他的拆入思路实际上是分为2步
        //1.为要去插入的元素挪位置(这里相当于把每个元素,往后面备份一份,不是真的移动)
        //从 最后一个 有效元素开始到要拆入的位置整体去往后移动, [1,2,3,4]-->[1,2,2,3,4](插入到下标为1的位置)
        //2.开始去插入元素(把下标为1的元素替换掉)

        //1.挪位置
        for (int i = size; i >index; i++) {
            elementData[i ] = elementData[i-1];
        }
        //2.插入元素
        elementData[index] = e;
        size++;
        return true;
    }

    //-----------------------4.根据下标去获取元素----------------------------

    /**
     *
     * @param index 要获取的元素的下标
     * @return      true表示成功,false表示失败
     */
    public int get(int index){
        if(index<0||index>=size()){
            throw  new IndexOutOfBoundsException("下标越界");
        }
        return elementData[index];
    }

    //-----------------------5.删除指定下标位置的元素------------------

    public int remove(int index){

        if(index<0||index>=size){
            throw new IndexOutOfBoundsException("下标越界");
        }

        //记录一下被删除的元素
        int oldVal=elementData[index];

        //从后往前的去覆盖
        //{1,2,3,4}-->{1,,3,4}-->{1,3,4}
        for (int i = size-1; i >index; i--) {
            elementData[i-1]=elementData[i];
        }

        return oldVal;
    }

    //----------------------6.修改下标指定元素的值-----------------------

    /**
     *
     * @param index 要修改的下标
     * @param e     要修改的元素
     */
    public void set(int index,int e){
        if(index<0||index>size){
            throw  new IndexOutOfBoundsException("下标越界");
        }
        elementData[index]=e;
    }


    //---------------------7.判断是不是包含某个元素-----------------------

    /**
     *
     * @param e 要去看的目标值
     * @return
     */
    public  boolean contains(int e){
        for (int i1 = 0; i1 < size; i1++) {
            if(elementData[i1]==e){
                return  true;
            }
        }
        return false;

    }

    //----------------------8.判断顺序表是不是空----------------------

    /**
     *
     * @return 为空返回true
     */
    public boolean isEmpty(){
        return  size==0;
    }


//------------------------9.清空顺序表------------------------

    public void clear(){
        size=0;
    }

    //测试
    public static void main(String[] args) {
        MyArrayList list= new MyArrayList();
        list.add(20);
        list.add(15);

    }

}


