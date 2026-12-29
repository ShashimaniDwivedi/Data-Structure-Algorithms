// #include<stdio.h>
// A pointer is a variable that stores an address.
int main(){
    int x = 10;

int *p = &x;
// *Here * means:

// p is a pointer to int.
// Go to the address stored in p and get the value there

// void fun() {
//     int x = 10;
// }

// x is typically stored on the stack.

// When fun() finishes, its stack storage is automatically reclaimed.

// But suppose you need memory that remains available beyond the current function's local variables.

// That's where heap memory comes in.

// C provides:

// malloc()
// calloc()
// realloc()
// free()

// These are dynamic memory allocation functions.

// They operate primarily on the heap.


// malloc means memory allocation
//malloc(size of bytes)
//malloc return the address of first byte of that memory
// malloc return a void * generic pointer
//calloc means contigious allocation
// calloc(number_of_elements, size_of_each_element);
// int *p = calloc(5, sizeof(int));
//mallloc does not initialize value at creation
//calloc initialize value 0 at initialization
//free(p) it is use to free the memory allocated by malloc calloc
//A dangling pointer is a pointer that still contains an address,
// but the memory at that address is no longer valid for you to use.
//p still contains an old address, but that memory is no longer valid to access.
/* java has:

class Student {
    int age;
    String name;
}

C has:

struct Student {
    int age;
    char name[50];
};

A struct groups multiple pieces of data together. */

printf("%d", *p);
}