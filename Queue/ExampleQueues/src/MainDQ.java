public class MainDQ
{
    static void main(String[] args) {
        DQ dq = new DQ(5);
        dq.display();

        System.out.println("Insert at Rear");
        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);
        dq.display();
        System.out.println();

        System.out.println("Insert at Front");
        dq.insertFront(5);
        dq.insertFront(2);

        dq.display();
        System.out.println();

        System.out.println("Delete Front : " + dq.deleteFromFront());
        dq.display();
        System.out.println();

        System.out.println("Delete Rear : " + dq.deleteFromRear());
        dq.display();
        System.out.println();

        System.out.println("Insert Rear");
        dq.insertRear(40);
        dq.display();
        System.out.println();

        System.out.println("Insert Front");
        dq.insertFront(1);
        dq.display();
    }
}


//Best Easy LeetCode Problems for Your Current Level
//#	LeetCode Problem	                                            Main Concepts	                    Difficulty
//1	412. Fizz Buzz	                                                if-else, %, loops	                🟢 Easy
//2	1342. Number of Steps to Reduce a Number to Zero	            while, %, /, if	                    🟢 Easy
//3	1281. Subtract the Product and Sum of Digits of an Integer	    while, %, /	                        🟢 Easy
//4	231. Power of Two	                                            while, %, /	                        🟢 Easy
//5	326. Power of Three	                                            while, %, /	                        🟢 Easy
//6	342. Power of Four	                                            while, %, /	                        🟢 Easy
//7	1290. Convert Binary Number in a Linked List to Integer	        Linked List	                        🟢 Easy
//8	1523. Count Odd Numbers in an Interval Range	                Conditions, arithmetic	            🟢 Easy
//9	1716. Calculate Money in Leetcode Bank	                        Loops, arithmetic	                🟢 Easy
//10	2413. Smallest Even Multiple	                            Conditions, %	                    🟢 Easy
//11	2652. Sum Multiples	                                        for, %, conditions	                🟢 Easy
//12	2520. Count the Digits That Divide a Number	                %, /, loops	                        🟢 Easy
//13	258. Add Digits	                                            Nested loops / digit manipulation	🟢 Easy
//14	9. Palindrome Number	                                    %, /, loops, conditions	            🟢 Easy
//15	7. Reverse Integer	                                        %, /, loops, conditions	            🟢 Medium*
//        16	202. Happy Number	                                while, %, /, conditions	            🟢 Easy
//17	263. Ugly Number	                                        %, loops, conditions	            🟢 Easy
//18	172. Factorial Trailing Zeroes	                            Loops, division	                    🟢 Medium*
//        19	509. Fibonacci Number	                            Variables, loops	                🟢 Easy
//20	1137. N-th Tribonacci Number	                            Variables, loops