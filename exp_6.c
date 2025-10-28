#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <pthread.h>
#include <unistd.h>
#define MAX_MSG 100
char tcp_messages[MAX_MSG][100];
char udp_messages[MAX_MSG][100];
int tcp_count = 0, udp_count = 0;
pthread_mutex_t lock;
void *tcp_sender(void *arg) {
    char msg[100];
    while (1) {
        printf("\n[You - TCP] ");
        fgets(msg, sizeof(msg), stdin);
        msg[strcspn(msg, "\n")] = 0;

        if (strlen(msg) == 0) continue;

        pthread_mutex_lock(&lock);
        strcpy(tcp_messages[tcp_count++], msg);
        pthread_mutex_unlock(&lock);
        usleep(200000);
    }
    return NULL;
}
void *udp_sender(void *arg) {
    char msg[100];
    while (1) {
        printf("\n[You - UDP] ");
        fgets(msg, sizeof(msg), stdin);
        msg[strcspn(msg, "\n")] = 0;

        if (strlen(msg) == 0) continue;

        pthread_mutex_lock(&lock);
        strcpy(udp_messages[udp_count++], msg);
        pthread_mutex_unlock(&lock);
        usleep(200000);
    }
    return NULL;
}
void *tcp_receiver(void *arg) {
    int last_seen = 0;
    while (1) {
        pthread_mutex_lock(&lock);
        while (last_seen < tcp_count) {
            printf("\n[Friend - TCP] %s\n", tcp_messages[last_seen]);
            last_seen++;
        }
        pthread_mutex_unlock(&lock);
        usleep(300000);
    }
    return NULL;
}
void *udp_receiver(void *arg) {
    int last_seen = 0;
    while (1) {
        pthread_mutex_lock(&lock);
        while (last_seen < udp_count) {
            printf("\n[Friend - UDP] %s\n", udp_messages[last_seen]);
            last_seen++;
        }
        pthread_mutex_unlock(&lock);
        usleep(300000);
    }
    return NULL;
}
int main() {
    pthread_t t1, t2, t3, t4;
    pthread_mutex_init(&lock, NULL);
    printf("Press Ctrl+C to exit\n\n");
    pthread_create(&t1, NULL, tcp_sender, NULL);
    pthread_create(&t2, NULL, udp_sender, NULL);
    pthread_create(&t3, NULL, tcp_receiver, NULL);
    pthread_create(&t4, NULL, udp_receiver, NULL);
    pthread_join(t1, NULL);
    pthread_join(t2, NULL);
    pthread_join(t3, NULL);
    pthread_join(t4, NULL);
    return 0;
}
