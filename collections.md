what is list in java?

A list is a collections that stores multiple values maintains insertion order allows duplicate element

List is interface present in util. package

List Intialization
--------------------

List<Integer> list=new ArrayList<>();

Methods in list
----------------
1. add(element)

2. add(index,element)
3. get()  ----access element
4. set()  -----replace the element
5. remove()  ---by index
6. list.remove(Integer.valueOf(20))---remove by value
7. size()
8.Contains(elements)
9.isEmpty()

Accessing all elements though for each
--------------------------------------
for(int n:list){
    System.out.println(n);
}
