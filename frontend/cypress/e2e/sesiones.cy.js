describe('Sesiones', () => {
  beforeEach(() => {
    cy.visit('/login')
    cy.get('input[placeholder="Tu usuario"]').type('admin')
    cy.get('input[placeholder="Tu contraseña"]').type('admin123')
    cy.get('button[type="submit"]').click()
    cy.url().should('include', '/')
  })

  it('Muestra la vista de sesiones', () => {
    cy.visit('/sesiones')
    cy.contains('Historial de Sesiones', { timeout: 10000 }).should('be.visible')
  })

  it('Inicia una sesion en un recurso libre', () => {
    cy.contains('Iniciar juego', { timeout: 10000 }).first().click()
    cy.url().should('include', '/sesiones/')
    cy.contains('Sesión #').should('be.visible')
    cy.contains('INICIADA').should('be.visible')
  })

  it('Finaliza una sesion activa', () => {
    cy.contains('Ver sesión en curso').first().click()
    cy.url().should('include', '/sesiones/')
    cy.on('window:confirm', () => true)
    cy.contains('Finalizar sesión').click()
    cy.contains('TERMINADA').should('be.visible')
  })
})
