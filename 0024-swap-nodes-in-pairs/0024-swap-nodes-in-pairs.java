class Solution {
    public ListNode swapPairs(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode curr = head;
        ListNode newHead = head.next;
        ListNode prev = null;

        while (curr != null && curr.next != null) {

            ListNode next = curr.next;

            // Swap
            curr.next = next.next;
            next.next = curr;

            // Connect previous pair
            if (prev != null) {
                prev.next = next;
            }

            // Move pointers
            prev = curr;
            curr = curr.next;
        }

        return newHead;
    }
}