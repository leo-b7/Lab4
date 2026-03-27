import edu.princeton.cs.algs4.*;

public class Tour {
    
    private Node first;
    private int size;  // Track size for O(1) size() method

    private class Node {
        private Point p;
        private Node next;
        
        Node(Point point) {
            this.p = point;
            this.next = null;
        }
    }
    
    // Create an empty tour
    public Tour() {
        first = null;
        size = 0;
    }
    
    // Print the tour to standard output
    public void show() {
        Node current = first;
        while (current != null) {
            StdOut.println(current.p);
            current = current.next;
        }
    }
    
    // Draw the tour to standard draw
    public void draw() {
        if (first == null || size == 1) return;
        
        Node current = first;
        // Draw all edges except the last back to start
        while (current.next != null) {
            current.p.drawTo(current.next.p);
            current = current.next;
        }
        // last point back to first
        if (first != null && current != null) {
            current.p.drawTo(first.p);
        }
    }
    
    // Number of points on tour, simplified 
    public int size() {
        return size; 
    }
    
    // Return the total distance of the tour
    public double distance() {
        if (first == null || size == 1) return 0.0;
        
        double totalDistance = 0.0;
        Node current = first;
        
        // Add distances btwn consecutive points
        while (current.next != null) {
            totalDistance += current.p.distanceTo(current.next.p);
            current = current.next;
        }
        // Add distance from last point back to first
        totalDistance += current.p.distanceTo(first.p);
        
        return totalDistance;
    }
    
    // Insert p using nearest neighbor heuristic
    public void insertNearest(Point p) {
        Node newNode = new Node(p);
         // If tour is empty, just add the point
        if (first == null) {
            first = newNode;
            size++;
            return;
        }
        // If tour has only one point, add the new point after it
        if (size == 1) {
            first.next = newNode;
            size++;
            return;
        }
        // Find the point in the tour closest to p
        Node current = first;
        Node closestNode = first;
        double minDistance = current.p.distanceTo(p);
        
        while (current != null) {
            double dist = current.p.distanceTo(p);
            if (dist < minDistance) {
                minDistance = dist;
                closestNode = current;
            }
            current = current.next;
        }
        
        // Insert the new node after closest node
        newNode.next = closestNode.next;
        closestNode.next = newNode;
        size++;
    }
    
    // Insert p using smallest increase hueristic
    public void insertSmallest(Point p) {
        Node newNode = new Node(p);
        
        // If tour is empty, add point
        if (first == null) {
            first = newNode;
            size++;
            return;
        }
        
        // If tour only one point, add new point after it
        if (size == 1) {
            first.next = newNode;
            size++;
            return;
        }
        // Find insertion point that causes the smallest increase in tour length
        Node current = first;
        Node bestInsertionPoint = first;
        double smallestIncrease = Double.POSITIVE_INFINITY;
        
        // For each possible insertion point (between current and current.next)
        while (current != null) {
            Node nextNode = current.next;
            
            // Calculate the increase if we insert p between current and nextNode
            double increase;
            
            if (nextNode != null) {
                // Calculate original distance between current and next
                double originalDist = current.p.distanceTo(nextNode.p);
                // Calculate new distances after insertion
                double newDist1 = current.p.distanceTo(p);
                double newDist2 = p.distanceTo(nextNode.p);
                increase = (newDist1 + newDist2) - originalDist;
            } else {
                // At the last node, insertion would be between last and first
                double originalDist = current.p.distanceTo(first.p);
                double newDist1 = current.p.distanceTo(p);
                double newDist2 = p.distanceTo(first.p);
                increase = (newDist1 + newDist2) - originalDist;
            }
            
            if (increase < smallestIncrease) {
                smallestIncrease = increase;
                bestInsertionPoint = current;
            }
            
            current = current.next;
        }
        // Insert the new node after the best point
        if (bestInsertionPoint.next != null) {
            newNode.next = bestInsertionPoint.next;
            bestInsertionPoint.next = newNode;
        } else {
            // Insert at the end (between last and first)
            bestInsertionPoint.next = newNode;
            newNode.next = first;
        }
        size++;
    }
    // Helper method for InOrderInsertion client 
    public void insertInOrder(Point p) {
        Node newNode = new Node(p);
        if (first == null) {
            first = newNode;
        } else {
            Node current = first;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }
}