
#include <stdio.h>
#include<stdbool.h>


void swap(int arr[], int i, int j) {
    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}

void bubbleSort(int arr[], int n) {

    for (int i = 0; i < n - 1; i++) {

        bool swapped = false;

        for (int j = 0; j < n - i - 1; j++) {

            if (arr[j] > arr[j + 1]) {
                swap(arr, j, j + 1);
                swapped = true;
            }
        }

        
        if (swapped == false)
            break;
    }
}
void bubbleRec(int arr[],int n){
    if(n==1)return;
    for(int i=0;i<n-1;i++){
        if(arr[i]>arr[i+1]){
        swap(arr,i,i+1);
        }
    }
    bubbleRec(arr,n-1);
}

void selectionSort(int arr[],int n){
   
    for(int j=0;j<n;j++){
       int min=j;
    for(int i=j+1;i<n;i++){
        if(arr[min]>arr[i]){
            min=i;
        }
    }
        
    swap(arr,min,j);
        }
}
void selectionRec(int arr[], int n, int j) {
    
    if (j == n - 1)
        return;
    
    int min = j;

    for (int i = j + 1; i < n; i++) {
        if (arr[i] < arr[min]) {
            min = i;
        }
    }

    swap(arr, min, j);
    selectionRec(arr, n, j + 1);
}

void insertionSort(int arr[],int n){
    for(int i=1;i<n;i++){
        int j=i;
        while(j>0 && arr[j]<arr[j-1]){
            swap(arr,j,j-1);
            j--;
        }
    }
}
void insertRec(int arr[], int n) {

    if (n <= 1)
        return;

    insertRec(arr, n - 1);

    int j = n - 1;

    while (j > 0 && arr[j] < arr[j - 1]) {
        swap(arr, j, j - 1);
        j--;
    }
}

int partition(int arr[],int l,int r){
    int i=l;
    int pivot=arr[l];
    for(int j=l+1;j<r;j++){
        if(pivot>arr[j]){
            i++;
            swap(arr,i,j);
        }
    }
    swap(arr,i,l);
    return i;
}

void quickSort(int arr[],int l,int r){
    if(l<r){
        int pivot=partition(arr,l,r);
        quickSort(arr,l,pivot-1);
        quickSort(arr,pivot+1,r);
    }
}

int binarySearch(int arr[],int k,int n){
    int low=0;
    int high=n-1;
    while(low<high){
        int mid=low+(high-low)/2;
        if(arr[mid]==k)return mid;
        else if(arr[mid]<k)low=mid+1;
        else high=mid-1;
    }
    return -1;
}

int main() {

    int arr[6] = {2, 3, 1, 4, 5, 6};

    // bubbleSort(arr, 6);
    // selectionSort(arr,6);
    // insertionSort(arr,6);
    // quickSort(arr,0,6);
    // bubbleRec(arr,6);
    // selectionRec(arr, 6, 0);
    insertRec(arr,6);
    int a=binarySearch(arr,3,6);
    printf("Element 3 is found at idx : %d\n",a);


    for (int i = 0; i < 6; i++) {
        printf("%d ", arr[i]);
    }

    return 0;
}
