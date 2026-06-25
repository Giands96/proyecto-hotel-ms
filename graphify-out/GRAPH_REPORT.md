# Graph Report - backend  (2026-06-25)

## Corpus Check
- 51 files · ~3,984 words
- Verdict: corpus is large enough that graph structure adds value.

## Summary
- 218 nodes · 209 edges · 36 communities (7 shown, 29 thin omitted)
- Extraction: 91% EXTRACTED · 9% INFERRED · 0% AMBIGUOUS · INFERRED: 18 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- [[_COMMUNITY_Community 0|Community 0]]
- [[_COMMUNITY_Community 1|Community 1]]
- [[_COMMUNITY_Community 2|Community 2]]
- [[_COMMUNITY_Community 3|Community 3]]
- [[_COMMUNITY_Community 4|Community 4]]
- [[_COMMUNITY_Community 5|Community 5]]
- [[_COMMUNITY_Community 6|Community 6]]
- [[_COMMUNITY_Community 7|Community 7]]
- [[_COMMUNITY_Community 8|Community 8]]
- [[_COMMUNITY_Community 9|Community 9]]
- [[_COMMUNITY_Community 10|Community 10]]
- [[_COMMUNITY_Community 11|Community 11]]
- [[_COMMUNITY_Community 12|Community 12]]
- [[_COMMUNITY_Community 13|Community 13]]
- [[_COMMUNITY_Community 14|Community 14]]
- [[_COMMUNITY_Community 15|Community 15]]
- [[_COMMUNITY_Community 16|Community 16]]
- [[_COMMUNITY_Community 17|Community 17]]
- [[_COMMUNITY_Community 18|Community 18]]
- [[_COMMUNITY_Community 19|Community 19]]
- [[_COMMUNITY_Community 20|Community 20]]
- [[_COMMUNITY_Community 21|Community 21]]
- [[_COMMUNITY_Community 22|Community 22]]
- [[_COMMUNITY_Community 23|Community 23]]
- [[_COMMUNITY_Community 24|Community 24]]
- [[_COMMUNITY_Community 25|Community 25]]
- [[_COMMUNITY_Community 26|Community 26]]
- [[_COMMUNITY_Community 27|Community 27]]
- [[_COMMUNITY_Community 28|Community 28]]
- [[_COMMUNITY_Community 29|Community 29]]
- [[_COMMUNITY_Community 30|Community 30]]
- [[_COMMUNITY_Community 31|Community 31]]
- [[_COMMUNITY_Community 32|Community 32]]
- [[_COMMUNITY_Community 33|Community 33]]
- [[_COMMUNITY_Community 34|Community 34]]
- [[_COMMUNITY_Community 35|Community 35]]

## God Nodes (most connected - your core abstractions)
1. `Flujo Completo del Proyecto — Hotel Reservas` - 13 edges
2. `FacturacionService` - 8 edges
3. `HabitacionController` - 8 edges
4. `ReservaController` - 8 edges
5. `ReservaService` - 8 edges
6. `JwtAuthenticationFilter` - 7 edges
7. `GlobalExceptionHandler` - 7 edges
8. `FacturacionController` - 7 edges
9. `HabitacionService` - 7 edges
10. `GatewayFilter` - 6 edges

## Surprising Connections (you probably didn't know these)
- None detected - all connections are within the same source files.

## Communities (36 total, 29 thin omitted)

### Community 0 - "Community 0"
Cohesion: 0.12
Nodes (3): FacturacionController, FacturaRepository, FacturacionService

### Community 2 - "Community 2"
Cohesion: 0.09
Nodes (4): FacturacionClient, ReservaController, ReservaRepository, ReservaService

### Community 4 - "Community 4"
Cohesion: 0.18
Nodes (3): UsuarioRepository, JwtUtil, AuthService

### Community 6 - "Community 6"
Cohesion: 0.08
Nodes (25): 1. Registrar usuario, 2. Iniciar sesión (obtener JWT), 4. Crear reserva, 5. Generar factura, 6. Cobrar factura (marcar como PAGADA), 7. Ver facturas, 8. Cancelar reserva (libera la habitación y cancela factura), 9. Ver reservas por cliente (+17 more)

### Community 29 - "Community 29"
Cohesion: 0.40
Nodes (5): 3. Listar habitaciones disponibles, 3a. Crear habitación (admin), code:bash (curl -s http://localhost:8080/api/habitaciones/disponibles \), code:json ([), code:bash (curl -s -X POST http://localhost:8080/api/habitaciones \)

### Community 30 - "Community 30"
Cohesion: 0.24
Nodes (4): CorsConfig, JwtAuthenticationFilter, GlobalFilter, Ordered

### Community 35 - "Community 35"
Cohesion: 0.40
Nodes (5): code:block18 (Registro ──> Login (JWT) ──> Ver habitaciones ──> Crear rese), code:bash (# Para no estar pegando el token todo el tiempo:), code:powershell (# En PowerShell:), Resumen del flujo completo, Variables de entorno útiles

## Knowledge Gaps
- **33 isolated node(s):** `AuthResponse`, `LoginRequest`, `RegisterRequest`, `Usuario`, `ReservaDTO` (+28 more)
  These have ≤1 connection - possible missing edges or undocumented components.
- **29 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Flujo Completo del Proyecto — Hotel Reservas` connect `Community 6` to `Community 35`, `Community 29`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Why does `HabitacionService` connect `Community 1` to `Community 3`?**
  _High betweenness centrality (0.006) - this node is a cross-community bridge._
- **What connects `AuthResponse`, `LoginRequest`, `RegisterRequest` to the rest of the system?**
  _33 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Community 0` be split into smaller, more focused modules?**
  _Cohesion score 0.12105263157894737 - nodes in this community are weakly interconnected._
- **Should `Community 2` be split into smaller, more focused modules?**
  _Cohesion score 0.09230769230769231 - nodes in this community are weakly interconnected._
- **Should `Community 6` be split into smaller, more focused modules?**
  _Cohesion score 0.07692307692307693 - nodes in this community are weakly interconnected._