describe('Login', () => {
  beforeEach(() => {
    cy.visit('/login')
  })

  it('Muestra el formulario de login', () => {
    cy.contains('PoolManager').should('be.visible')
    cy.get('input[placeholder="Tu usuario"]').should('be.visible')
    cy.get('input[placeholder="Tu contraseña"]').should('be.visible')
  })

  it('Redirige a recursos con credenciales correctas', () => {
    cy.get('input[placeholder="Tu usuario"]').type('admin')
    cy.get('input[placeholder="Tu contraseña"]').type('admin123')
    cy.get('button[type="submit"]').click()
    cy.url().should('include', '/')
    cy.contains('Recursos').should('be.visible')
  })

  it('Muestra error con credenciales incorrectas', () => {
    cy.get('input[placeholder="Tu usuario"]').type('usuariofalso')
    cy.get('input[placeholder="Tu contraseña"]').type('clavefalsa')
    cy.get('button[type="submit"]').click()
    cy.contains('Usuario o contraseña incorrectos').should('be.visible')
  })
})
