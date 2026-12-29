// #include <stdio.h>
// #include <stdlib.h>

// struct Node {
//     int data;
//     struct Node *next;
// };

// // Insert at the end
// void insertEnd(struct Node **head, int data) {

//     struct Node *newNode = malloc(sizeof(struct Node));

//     newNode->data = data;
//     newNode->next = NULL;

//     if (*head == NULL) {
//         *head = newNode;
//         return;
//     }

//     struct Node *temp = *head;

//     while (temp->next != NULL) {
//         temp = temp->next;
//     }

//     temp->next = newNode;
// }

// // Display
// void display(struct Node *head) {

//     struct Node *temp = head;

//     while (temp != NULL) {
//         printf("%d -> ", temp->data);
//         temp = temp->next;
//     }

//     printf("NULL\n");
// }

// // Delete from beginning
// void deleteBeginning(struct Node **head) {

//     if (*head == NULL) {
//         printf("List is empty\n");
//         return;
//     }

//     struct Node *temp = *head;

//     *head = (*head)->next;

//     free(temp);
// }

// // Delete from end
// void deleteEnd(struct Node **head) {

//     if (*head == NULL) {
//         printf("List is empty\n");
//         return;
//     }

//     // Only one node
//     if ((*head)->next == NULL) {
//         free(*head);
//         *head = NULL;
//         return;
//     }

//     struct Node *temp = *head;

//     // Go to second-last node
//     while (temp->next->next != NULL) {
//         temp = temp->next;
//     }

//     // Delete last node
//     free(temp->next);

//     temp->next = NULL;
// }

// // Delete a node by value
// void deleteValue(struct Node **head, int value) {

//     if (*head == NULL) {
//         printf("List is empty\n");
//         return;
//     }

//     // If first node contains the value
//     if ((*head)->data == value) {

//         struct Node *temp = *head;

//         *head = (*head)->next;

//         free(temp);

//         return;
//     }

//     struct Node *temp = *head;

//     while (temp->next != NULL &&
//            temp->next->data != value) {

//         temp = temp->next;
//     }

//     // Value not found
//     if (temp->next == NULL) {
//         printf("%d not found\n", value);
//         return;
//     }

//     // Node to delete
//     struct Node *deleteNode = temp->next;

//     // Connect previous node to next node
//     temp->next = deleteNode->next;

//     free(deleteNode);
// }

// int main() {

//     struct Node *head = NULL;

//     // Insert
//     insertEnd(&head, 10);
//     insertEnd(&head, 20);
//     insertEnd(&head, 30);
//     insertEnd(&head, 40);

//     printf("Original List:\n");
//     display(head);

//     // Delete beginning
//     deleteBeginning(&head);

//     printf("After deleting beginning:\n");
//     display(head);

//     // Delete end
//     deleteEnd(&head);

//     printf("After deleting end:\n");
//     display(head);

//     // Delete by value
//     deleteValue(&head, 20);

//     printf("After deleting 20:\n");
//     display(head);

//     return 0;
// }