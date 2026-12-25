
#include <stdio.h>
#include <stdlib.h>
struct node {
    int data;
    struct node *next;
};
int main() {
    struct node *head = NULL, *temp, *newnode;
    int n, i, pos;
    printf("Enter number of nodes: ");
    scanf("%d", &n);
    for (i = 0; i < n; i++) {
        newnode = malloc(sizeof(struct node));
        printf("Enter data: ");
        scanf("%d", &newnode->data);
        newnode->next = NULL;
        if (head == NULL)
            head = temp = newnode;
        else {
            temp->next = newnode;
            temp = newnode;
        }
    }
    printf("Enter position: ");
    scanf("%d", &pos);
    newnode = malloc(sizeof(struct node));
    printf("Enter new data: ");
    scanf("%d", &newnode->data);
    temp = head;
    if (pos == 1) {
        newnode->next = head;
        head = newnode;
    } else {
        for (i = 1; i < pos - 1; i++)
            temp = temp->next;
        newnode->next = temp->next;
        temp->next = newnode;
    }
    temp = head;
    printf("Linked List: ");
    while (temp != NULL) {
        printf("%d -> ", temp->data);
        temp = temp->next;
    }
    printf("NULL");
    return 0;
}