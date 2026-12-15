CREATE TABLE IF NOT EXISTS cliente (
    rut TEXT PRIMARY KEY,
    nombre_completo TEXT NOT NULL,
    telefono TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS producto (
    --Producto.
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_rut TEXT NOT NULL,
    tipo_producto TEXT NOT NULL CHECK (tipo_producto IN ('Queque', 'Brownie', 'Cupcake')),
    unidades INTEGER NOT NULL CHECK (unidades > 0),
    delivery INTEGER NOT NULL CHECK (delivery IN (0, 1)),
    ubicacion TEXT CHECK (ubicacion IS NULL OR length(ubicacion) <=80),
    fecha TEXT NOT NULL,
    hora TEXT NOT NULL,
    estado TEXT NOT NULL CHECK (estado IN ('Pedido recibido', 'En preparación', 'Esperando retiro', 'En camino', 'Retirado', 'Entregado')),--En la interfaz, los estados se deben mostrar separado si se marca delivery o no.
    valor REAL NOT NULL CHECK (valor >0),
    --Brownie
    porcentaje_cacao INTEGER CHECK (porcentaje_cacao IS NULL OR porcentaje_cacao IN (50, 60, 70, 80)),
    textura_brownie TEXT CHECK (textura_brownie IS NULL OR textura_brownie IN ('Chewie', 'Fudgy', 'Cakey')),
    --Cupcake.
    sabor_cupcake TEXT CHECK (sabor_cupcake IS NULL OR sabor_cupcake IN ('Vainilla', 'Chocolate')),
    decorado_crema_cupcake INTEGER CHECK (decorado_crema_cupcake IS NULL OR decorado_crema_cupcake IN (0, 1)),
    relleno_cupcake TEXT CHECK (relleno_cupcake IS NULL OR relleno_cupcake IN ('Chocolate', 'Crema pastelera', 'Manjar', 'Nutella', 'Mermelada')),
    --Queque.
    complemento_queque TEXT CHECK (complemento_queque IS NULL OR complemento_queque IN ('Nueces', 'Chips de chocolate', 'Mostacilla')),
    sabor_queque TEXT CHECK (sabor_queque IS NULL OR sabor_queque IN ('Vainilla', 'Chocolate', 'Naranja', 'Marmoleado')),
    FOREIGN KEY (cliente_rut) REFERENCES cliente(rut)
);