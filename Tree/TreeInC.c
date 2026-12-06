
#include <stdio.h>
#include <stdlib.h>

// Structure of a Node
struct Node {
    int data;
    struct Node *left;
    struct Node *right;
};

// Create a new node
struct Node* createNode(int data) {

    struct Node* newNode =
        (struct Node*)malloc(sizeof(struct Node));

    if (newNode == NULL) {
        printf("Memory allocation failed\n");
        exit(1);
    }

    newNode->data = data;
    newNode->left = NULL;
    newNode->right = NULL;

    return newNode;
}

// Inorder: Left -> Root -> Right
void inorder(struct Node* root) {

    if (root == NULL) {
        return;
    }

    inorder(root->left);

    printf("%d ", root->data);

    inorder(root->right);
}

// Preorder: Root -> Left -> Right
void preorder(struct Node* root) {

    if (root == NULL) {
        return;
    }

    printf("%d ", root->data);

    preorder(root->left);

    preorder(root->right);
}

// Postorder: Left -> Right -> Root
void postorder(struct Node* root) {

    if (root == NULL) {
        return;
    }

    postorder(root->left);

    postorder(root->right);

    printf("%d ", root->data);
}

// BFS / Level Order Traversal
void bfs(struct Node* root) {

    if (root == NULL) {
        return;
    }

    // Queue for storing node addresses
    struct Node* queue[100];

    int front = 0;
    int rear = 0;

    // Insert root into queue
    queue[rear++] = root;

    while (front < rear) {

        // Remove front node
        struct Node* temp = queue[front++];

        printf("%d ", temp->data);

        // Insert left child
        if (temp->left != NULL) {
            queue[rear++] = temp->left;
        }

        // Insert right child
        if (temp->right != NULL) {
            queue[rear++] = temp->right;
        }
    }
}

// Free the allocated memory
void freeTree(struct Node* root) {

    if (root == NULL) {
        return;
    }

    freeTree(root->left);
    freeTree(root->right);

    free(root);
}

int main() {

    // Creating Binary Tree

    struct Node* root = createNode(10);

    root->left = createNode(20);
    root->right = createNode(30);

    root->left->left = createNode(40);
    root->left->right = createNode(50);

    root->right->left = createNode(60);
    root->right->right = createNode(70);

    printf("Inorder Traversal: ");
    inorder(root);

    printf("\nPreorder Traversal: ");
    preorder(root);

    printf("\nPostorder Traversal: ");
    postorder(root);

    printf("\nBFS Traversal: ");
    bfs(root);

    freeTree(root);

    return 0;
}
