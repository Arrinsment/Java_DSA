package 链表;

public class MyLinkedList {


    //这里是静态内部类,他不和外部任何一个外部类绑定,没有属于外部类一说
    //就是在这个MyLinkded的这个外部类中我也可以去创建这个内部类的对象的,直接new ,而不是要靠MyLinkedList.new Node这样

    //先说说什么是链表
    //链表有2部分组成
    //第一部分是data,也就是传过来的数据
    //第二部分是记录的和他连接的下一个的节点的地址
    //然后其实这个记录的地址不是和数据分开的,你是可以通过和他连接下一个地址,去访问到他连接的下一个地址的数据的
    //可以这样说我的这个节点地址本身,我是不知道我自己的地址的(除非通过上一个的节点的next,然后去把地址进行记录下来,因为这里有头节点)
    // 我只知道下一个节点地址,下一然后利用地址去访问,下个节点的数据
    //这样一个,一个的节点连接就形成了链表

    private  static  class  Node{
       int data;
       Node next;
       public Node(int data){
           this.data=data;
           this.next=null;
       }
    }

    //创建一个头结点(哨兵节点,不存任何数据)
    private Node head;
    //记录链表的有效元素个数,方便size()
    private int size;

    /**
     * 构造:初始化链表,创建一个头结点
     */
    public  MyLinkedList(){
        //头结点 data随便给一个值,不参与业务,下一个指向的地址为空
        head=new Node(-1);
        head.next=null;
    }

    //----------------------------------1.尾插法---------------------------
    
    /**
     *
     * @param e 待插入元素
     * @return 添加成功返回true
     */
    public boolean add(int e){

        Node newNode = new Node(e);
        Node cur=head;

        //走到最后一个节点
        while(cur.next!=null){
            cur=cur.next;
        }
        cur.next=newNode;//(这里记录的是我在堆内存创建的那个节点的那个地址)
        size++;
        return true;
    }


    //--------------------------2.在指定下标位置去插入元素(对应的是list.add(index,e))---------------

    /**
     *
     * @param index 要在指定位置添加元素的下标
     * @param e     待插入元素
     * @return      成功返回true ,失败false
     */
    public boolean add(int index,int e){

        if (index<0||index>size){
            System.out.println("下标插入不合法");
            return false;
        }
        //要去插入的节点,newnode本质记录的就是你在堆内存中那个你要插入所指向的那个地址
        Node newnode = new Node(e);

        //cur去记录一下头节点的地址
        Node cur=head;

        //就是走到要插入下标的上一个节点
        for (int i = 0; i < index; i++) {
            cur=cur.next;
        }

        //开始去插入,这里一定要注意先后顺序,先去插要插入节点的右边的,然后在去插左边的(可以看2.1这张图)
        //不然反过来,没有意义,节点丢失
        newnode.next=cur.next;
        cur.next=newnode;
        size++;
        return true;

    }


    //---------------------------3.根据下标去获取元素,对应get(index)----------------------

    public int get(int index){
        if(index<0||index>=size){
            throw new IndexOutOfBoundsException("下标越界");
        }

        Node cur=head;
        for (int i = 0; i < index; i++) {
            cur=cur.next;
        }
        return cur.data;
    }


    //------------------------4.删除指定下标元素,对应remove(index)-----------------------
    /**
     *
     * @param index 要去删除元素的下标
     * @return 被删除的值
     */
    public int remove(int index){

        if(index<0||index>=size){
            throw  new IndexOutOfBoundsException("下标越界");
        }
        //这个删除下标元素,选择的策略是无视
        //就是越过要删除的元素,要去删除的左右2边的2个节点把直接建立连接

        //先去找到要删除元素的上一个元素的所记录地址(其实就是记录的他自己)
        //然后去找到被删除记录元素的地址(其实就是要删除元素的下一个元素的地址)

        //注意这个链表是带哨兵的,开始是从头结点往后去数的
        //第一次循环cur=cur.next记录的是下标为0元素的地址
        //第二次循环cur=cur.next记录的是下标为0元素的地址

        //循环几次,就是记录的第几个元素的下标元素的地址
        //循环第index-0次,就是直接得到的是cur就是本元素的地址,比如有3个节点(不包括头节点)[头->1->3->5]
        //要删除第2个节点(节点3),循环1次,得到的cur(cur=cur.next)得到的是1号元素的地址,然后此时cur.next就是
        //要去删除元素的地址,然后cur.next.next就要删除元素右边的地址


        Node cur=head;
        for(int i=0;i<index;i++){
            cur=cur.next;
        }

        Node deletedNode=cur.next;
        int dataed=deletedNode.data;
        cur.next=deletedNode.next;

        return dataed;
    }


    //---------------------------5.修改指定元素的下标对应(set(index,e))---------------------
    /**
     *
     * @param index  下标
     * @param e      新值
     */
    public void set(int index,int e){
        if(index<0||index>size){
            throw new IndexOutOfBoundsException("下标越界");
        }
        Node cur=head;

        //在提一句,比如你要修改下标为2的元素的,然后只会循环2次此时cur=cur.next,记录的地址是下标为1的
        //然后必须循环完后在加句cur,next
        for (int i = 0; i < index; i++) {
            cur=cur.next;
        }
        cur.next.data=e;
    }

    //------------------------6.判断是否包含某个元素,对应contains(e)---------------------------

    /**
     *
     * @param e 目标值
     * @return  找到返回true
     */
    public  boolean contains(int e){
        Node cur=head;
        while(cur.next!=null){
            if(cur.data==e){
                return true;
            }
            cur=cur.next;
        }
        return false;
    }

    //--------------------------7.获取有效元素的数量,对应size()----------------------------

    /**
     *
     * @return 元素个数
     */
    public int size(){
        return size;
    }

    //------------------------8.判断链表是否为空---------------------------------

    /**
     *
     * @return 若为空,则返回true
     */
    public boolean isEmpty(){
        return  size==0;
    }

    //-----------------------9.清空链表---------------------------
    public void clear(){
        head.next=null;
        size=0;
    }


    //-----------------------10.头插法--------------------------
    /**
     *
     * @param e 待插入元素
     */
    public void addFirst(int e){
        Node cur=head;
        Node newNode=new Node(e);
        newNode.next=cur.next;
        cur.next=newNode;
        size++;
    }
    //---------------------11.尾插法--------------------------------
    //见前面的第一个





    //---------------------12,遍历链表----------------------------

    /**
     * 遍历链表,打印所有元素
     */
    public  void listNode(){
        //p从第一个有效节点开始(head是哨兵头节点)
        Node p=head.next;
        while(p!=null){
            System.out.println(p.data);
            p=p.next;
        }
     /*
      //这里去写写第二种遍历方式
      Node cur=head;
        while(cur.next!=null){
            cur=cur.next;
            System.out.println(cur.data);
        }*/

    }




}