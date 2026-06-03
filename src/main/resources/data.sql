-- Clean up tables
DELETE FROM grievances;
DELETE FROM projects;
DELETE FROM budget;
DELETE FROM meetings;
DELETE FROM visitors;
DELETE FROM govt_departments;
DELETE FROM volunteers;
DELETE FROM emergency_incidents;

-- 1. Seed Budget Allocations (Fiscal Year 2025-2026)
INSERT INTO budget (category, total_allocated, total_spent, fiscal_year) VALUES 
('Roads', 5000000.00, 3200000.00, '2025-2026'),
('Water Supply', 3000000.00, 1850000.00, '2025-2026'),
('Electricity/Lighting', 1500000.00, 1200000.00, '2025-2026'),
('Sanitation/Garbage', 2000000.00, 950000.00, '2025-2026'),
('Others', 1000000.00, 450000.00, '2025-2026');

-- 2. Seed Infrastructure Projects (Ward Development)
INSERT INTO projects (name, description, category, status, start_date, expected_end_date, budget_allocated, budget_spent) VALUES
('Market Road Widening Phase 2', 'Widening and resurfacing of the main marketplace thoroughfare to ease traffic congestion.', 'Roads', 'ON_TRACK', '2025-10-01', '2026-08-30', 2500000.00, 1800000.00),
('Ward 12 Drinking Water Pipeline', 'Installation of high-density polyethylene drinking water pipes for 500+ households.', 'Water Supply', 'ON_TRACK', '2026-01-15', '2026-07-20', 1800000.00, 1250000.00),
('LED Streetlight Upgrade Drive', 'Transition of old halogen streetlights to smart high-efficiency LED lights across all main avenues.', 'Electricity/Lighting', 'COMPLETED', '2025-06-01', '2026-03-15', 1200000.00, 1200000.00),
('Sector 4 Drainage Restoration', 'Repairing broken storm drains and installing new rainwater harvesting catch pits.', 'Roads', 'DELAYED', '2025-09-10', '2026-04-30', 700000.00, 700000.00),
('Sanitation Smart Bins Installation', 'Deploying sensor-equipped modern garbage bins that notify garbage collection trucks when full.', 'Sanitation/Garbage', 'ON_TRACK', '2026-03-01', '2026-10-15', 800000.00, 300000.00);

-- 3. Seed Grievances/Citizen Complaints (featuring gps coordinates and Women Safety)
INSERT INTO grievances (title, description, location, gps_coordinates, category, severity, status, created_at) VALUES
('Severe Pothole Near Market Road Junction', 'There is a massive pothole in the middle of the busy market intersection causing traffic jams and minor accidents daily. Needs urgent patch repair.', 'Market Road, Ward 5', '18.5204, 73.8567', 'ROADS', 'HIGH', 'IN_PROGRESS', '2026-05-15 08:30:00'),
('Broken Streetlight Near Gandhi Park Gate', 'The streetlamp at the main gate of Gandhi Park has not been functional for over two weeks, making it extremely unsafe for evening walkers and senior citizens.', 'Gandhi Park Gate, Ward 7', '18.5312, 73.8445', 'ELECTRICITY', 'MEDIUM', 'PENDING', '2026-05-28 19:15:00'),
('Water Contamination in Sector B Pipeline', 'The tap water supplied to block B households has a yellowish tint and an iron smell for the past 4 days. Citizens are experiencing stomach infections.', 'Sector B Residential Area, Ward 12', '18.5145, 73.8612', 'WATER', 'HIGH', 'PENDING', '2026-05-29 07:00:00'),
('Overflowing Garbage Dumpster on 4th Cross', 'The community garbage bin on 4th cross is overflowing, and stray dogs are spreading the refuse all over the street. It has been 3 days since the collection truck arrived.', '4th Cross, Malleshwaram, Ward 3', '18.5402, 73.8290', 'GARBAGE', 'MEDIUM', 'RESOLVED', '2026-05-10 11:20:00'),
('Lack of Surveillance near Girls High School', 'Concern about dark spots and lack of functional CCTV cameras or security patrols near the High School during late evening tuition hours.', 'Girls High School Lane, Ward 10', '18.5089, 73.8499', 'WOMEN_SAFETY', 'HIGH', 'PENDING', '2026-05-29 16:30:00'),
('Missing Sewer Cover on Lakeview Road', 'The concrete manhole cover near Lakeview Apartments is missing, leaving a dangerous open hole on the pedestrian walkway. High hazard during rains.', 'Lakeview Road, Ward 4', '18.5288, 73.8654', 'ROADS', 'HIGH', 'RESOLVED', '2026-05-05 09:00:00');

-- 4. Seed Daily Office Meetings
INSERT INTO meetings (title, meeting_time, agenda, status) VALUES
('Ward Development Planning Review', '2026-05-30 10:00:00', 'Discussing drainage works budget allocation with municipal contractors.', 'COMPLETED'),
('Grievance Review with Ward Engineers', '2026-05-30 16:30:00', 'Reviewing the progress of Pothole and Streetlight complaints.', 'SCHEDULED'),
('Resident Welfare Association Meet', '2026-05-31 11:00:00', 'Public interaction to gather feedback on smart bins and water pipeline installation.', 'SCHEDULED');

-- 5. Seed Daily Office Visitor Logs
INSERT INTO visitors (name, purpose, visit_time, contact) VALUES
('Rajesh Deshmukh', 'Seeking permission for community festival loudspeakers', '2026-05-30 09:15:00', '9876543210'),
('Anjali Patil', 'Submit grievance regarding dirty drinking water supply', '2026-05-30 11:45:00', '8765432109'),
('Vikas Joshi', 'Discussing local park park upgrade plans', '2026-05-30 14:00:00', '7654321098');

-- 6. Seed Government Coordination Departments
INSERT INTO govt_departments (name, officer, pending_approvals, status) VALUES
('PWD', 'Executive Engineer S. K. Shinde', 3, 'NORMAL'),
('Water Dept.', 'Asst. Commissioner A. R. Rane', 2, 'NORMAL'),
('Electricity', 'Divisional Engineer P. V. Patil', 1, 'NORMAL'),
('Police', 'Senior Inspector M. D. Thorat', 0, 'NORMAL'),
('Health Dept.', 'Medical Officer Dr. S. S. Sawant', 4, 'ESCALATED');

-- 7. Seed Outreach Volunteers
INSERT INTO volunteers (name, booth_number, contact) VALUES
('Amit Shinde', 'Booth 12A (Kalanagar)', '9812345678'),
('Priya More', 'Booth 12B (Market Square)', '9823456789'),
('Sandeep Kadam', 'Booth 13A (Lakeview)', '9834567890'),
('Snehal Joshi', 'Booth 13B (Sector 4)', '9845678901');

-- 8. Seed Emergency Incident Alerts
INSERT INTO emergency_incidents (type, location, status, reported_at) VALUES
('FLOOD', 'Subway crossing near Sector 4 (Severe waterlogging)', 'ACTIVE', '2026-05-30 14:10:00'),
('ACCIDENT', 'Market Road main intersection (Vehicle collision blocking lanes)', 'RESOLVED', '2026-05-30 08:30:00'),
('FIRE', 'Sanitation recycling dumpyard in Ward 7 (Minor dry waste fire)', 'ACTIVE', '2026-05-30 15:20:00');
