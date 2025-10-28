#include <stdio.h>
#include <limits.h>

#define INF 999
#define N 5   // number of nodes (routers)

// ---------- Distance Vector Routing (Bellman-Ford) ----------
void distanceVector(int cost[N][N]) {
    int dist[N][N], via[N][N], i, j, k, count;

    for (i = 0; i < N; i++) {
        for (j = 0; j < N; j++) {
            dist[i][j] = cost[i][j];
            via[i][j] = j;
        }
    }

    do {
        count = 0;
        for (i = 0; i < N; i++) {
            for (j = 0; j < N; j++) {
                for (k = 0; k < N; k++) {
                    if (dist[i][j] > cost[i][k] + dist[k][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        via[i][j] = k;
                        count++;
                    }
                }
            }
        }
    } while (count != 0);

    printf("\n--- Distance Vector Routing Table ---\n");
    for (i = 0; i < N; i++) {
        printf("Router %d:\n", i);
        for (j = 0; j < N; j++) {
            printf("To %d via %d cost %d\n", j, via[i][j], dist[i][j]);
        }
        printf("\n");
    }
}

// ---------- Link State Routing (Dijkstra) ----------
void dijkstra(int graph[N][N], int src) {
    int dist[N], visited[N], i, j, count, u, v, min;

    for (i = 0; i < N; i++) {
        dist[i] = graph[src][i];
        visited[i] = 0;
    }

    dist[src] = 0;
    visited[src] = 1;

    for (count = 1; count < N - 1; count++) {
        min = INF;
        u = -1;

        for (i = 0; i < N; i++) {
            if (!visited[i] && dist[i] < min) {
                min = dist[i];
                u = i;
            }
        }

        visited[u] = 1;

        for (v = 0; v < N; v++) {
            if (!visited[v] && (min + graph[u][v] < dist[v])) {
                dist[v] = min + graph[u][v];
            }
        }
    }

    printf("\n--- Link State Routing (Dijkstra) from Router %d ---\n", src);
    for (i = 0; i < N; i++) {
        printf("To %d cost %d\n", i, dist[i]);
    }
}

int main() {
    int cost[N][N] = {
        {0, 2, INF, 1, INF},
        {2, 0, 3, 2, INF},
        {INF, 3, 0, 4, 5},
        {1, 2, 4, 0, 3},
        {INF, INF, 5, 3, 0}
    };

    distanceVector(cost);
    for (int i = 0; i < N; i++) {
        dijkstra(cost, i);
    }

    return 0;
}