import java.util.*;
public class Question10_LinkedListMomentum {
    static class Node {
        int mass,velocity; Node next;
        Node(int m,int v) { mass=m; velocity=v; }
    }
    static class ParticleList {
        Node head,tail;
        void add(int m,int v) {
            Node node=new Node(m,v);
            if(head==null) head=node; else tail.next=node;
            tail=node;
        }
        long totalMomentum() {
            long total=0;
            for(Node p=head;p!=null;p=p.next) total+=(long)p.mass*p.velocity;
            return total;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); ParticleList list=new ParticleList();
        for(int i=0;i<n;i++) list.add(sc.nextInt(),sc.nextInt());
        System.out.println(list.totalMomentum()); sc.close();
    }
}
