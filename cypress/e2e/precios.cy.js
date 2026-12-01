describe("GET /api/precio/busquedaPrecios", () => {
    const casos = [
        { nombre: "Test 1: petición a las 10:00 del día 14", fecha: "2020-06-14T10:00:00Z", tarifa: 1, precio: 35.5 },
        { nombre: "Test 2: petición a las 16:00 del día 14", fecha: "2020-06-14T16:00:00Z", tarifa: 2, precio: 25.45 },
        { nombre: "Test 3: petición a las 21:00 del día 14", fecha: "2020-06-14T21:00:00Z", tarifa: 1, precio: 35.5 },
        { nombre: "Test 4: petición a las 10:00 del día 15", fecha: "2020-06-15T10:00:00Z", tarifa: 3, precio: 30.5 },
        { nombre: "Test 5: petición a las 21:00 del día 16", fecha: "2020-06-16T21:00:00Z", tarifa: 4, precio: 38.95 },
    ];

    casos.forEach(({ nombre, fecha, tarifa, precio }) => {
        it(`${nombre} del producto 35455 (ZARA)`, () => {
            cy.request({
                method: "GET",
                url: "/api/precio/busquedaPrecios",
                qs: { fechaAplicacion: fecha, cadenaId: 1, productoId: 35455 },
                headers: { Accept: "application/json" },
            }).then((response) => {
                expect(response.status).to.eq(200);
                expect(response.body.productoId).to.eq(35455);
                expect(response.body.cadenaId).to.eq(1);
                expect(response.body.tarifa).to.eq(tarifa);
                expect(response.body.precio).to.eq(precio);
            });
        });
    });

    it("devuelve 404 si no hay tarifa aplicable", () => {
        cy.request({
            method: "GET",
            url: "/api/precio/busquedaPrecios",
            qs: { fechaAplicacion: "2020-06-14T10:00:00Z", cadenaId: 1, productoId: 99999 },
            failOnStatusCode: false,
        }).then((response) => {
            expect(response.status).to.eq(404);
        });
    });
});