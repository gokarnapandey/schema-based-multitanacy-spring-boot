<h1>Schema-Based Multi-Tenancy with Spring Boot</h1>

<p>
This project demonstrates how to implement <strong>schema-based multi-tenancy</strong> 
in a Spring Boot application using Hibernate.
</p>

<hr/>

<h2>Multi-Tenancy Strategy</h2>
<ul>
  <li>Single Database</li>
  <li>Multiple Schemas (One per Tenant)</li>
  <li>Schema selected dynamically per request</li>
</ul>

<hr/>

<h2>How It Works</h2>
<ol>
  <li>Client sends request with <code>X-Tenant-ID</code> header</li>
  <li>Tenant is resolved</li>
  <li>Hibernate calls <code>MultiTenantConnectionProvider</code></li>
  <li>Connection schema is switched dynamically:</li>
</ol>

<pre><code>connection.setSchema(schema);</code></pre>

<p>Query executes inside the correct tenant schema.</p>

<hr/>

<h2>Configuration</h2>

<h3>Enable Schema Multi-Tenancy</h3>

<pre><code>spring.jpa.properties.hibernate.multiTenancy=SCHEMA</code></pre>

<h3>Define Tenants (application.yml)</h3>

<pre><code>multitenancy:
  tenants:
    - identifier: tenant1
      enabled: true
      schema: tenant1_schema
    - identifier: tenant2
      enabled: true
      schema: tenant2_schema
</code></pre>

<hr/>

<h2>Database Setup</h2>

<p>Create schemas manually:</p>

<pre><code>CREATE SCHEMA tenant1_schema;
CREATE SCHEMA tenant2_schema;
</code></pre>

<p>Each schema must contain identical tables.</p>

<hr/>

<h2>Run Application</h2>

<pre><code>mvn spring-boot:run</code></pre>

<p>Make request:</p>

<pre><code>curl -H "X-Tenant-ID: tenant1" http://localhost:8080/api/users</code></pre>

<hr/>

<h2>Key Components</h2>
<ul>
  <li><strong>TenantDetails</strong> – Tenant configuration model</li>
  <li><strong>TenantDetailsService</strong> – Loads tenant metadata</li>
  <li><strong>ConnectionProvider</strong> – Switches schema dynamically</li>
  <li><strong>HibernatePropertiesCustomizer</strong> – Registers multi-tenancy support</li>
</ul>

<hr/>

<h2>Trade-Offs</h2>

<h3>Pros</h3>
<ul>
  <li>Strong data isolation</li>
  <li>Lower cost than database-per-tenant</li>
  <li>Single application instance</li>
</ul>

<h3>Cons</h3>
<ul>
  <li>Shared database resources</li>
  <li>Requires schema synchronization across tenants</li>
</ul>
