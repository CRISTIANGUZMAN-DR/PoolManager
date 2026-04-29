describe('Recursos', () => {
  beforeEach(() => {
    // Primero nos logueamos antes de cada test
    cy.visit('/login')
    cy.get('input[placeholder="Tu usuario"]').type('admin')
    cy.get('input[placeholder="Tu contraseña"]').type('admin123')
    cy.get('button[type="submit"]').click()
    cy.url().should('include', '/')
  })

  it('Muestra la lista de recursos', () => {
    cy.contains('Recursos').should('be.visible')
    cy.get('.card').should('have.length.greaterThan', 0)
  })

  it('Crea un nuevo recurso', () => {
    const nombre = `Mesa Test ${Date.now()}`

    cy.get('input[placeholder="Nombre"]').type(nombre)
    cy.get('select').first().select('BILLAR')
    cy.get('input[placeholder="Precio por hora"]').type('10000')
    cy.get('button[type="submit"]').click()

    cy.contains(nombre).should('be.visible')
  })

  it('No permite crear recurso con nombre duplicado', () => {
    cy.get('input[placeholder="Nombre"]').type('Mesa 1')
    cy.get('select').first().select('BILLAR')
    cy.get('input[placeholder="Precio por hora"]').type('10000')
    cy.get('button[type="submit"]').click()

    cy.get('.text-danger').should('be.visible')
  })
})
